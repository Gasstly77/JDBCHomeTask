package by.hometask.jdbchometask.repository;

import by.hometask.jdbchometask.config.JdbcConnection;
import by.hometask.jdbchometask.entity.PatientEntity;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientRepositoryImpl implements PatientRepository {
    private final JdbcConnection jdbcConnection;

    public PatientRepositoryImpl(JdbcConnection jdbcConnection) {
        this.jdbcConnection = jdbcConnection;
    }

    @Override
    public List<PatientEntity> getAll() {
        List<PatientEntity> patients = new ArrayList<>();
        try (Connection connection = jdbcConnection.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement("select * from hometask.patient");
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet == null) {
                patients.add(new PatientEntity());
                return patients;
            }
            while (resultSet.next()) {
                patients.add(getParamFromResultSet(resultSet));
            }
            return patients;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean add(String name, String surname, String diagnosis, String ward, String age) {
        String sql = "INSERT INTO hometask.patient " +
                "(id, name, surname, diagnosis, ward, age) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            long id = getMaxId();

            preparedStatement.setLong(1, id);
            preparedStatement.setString(2, name);
            preparedStatement.setString(3, surname);
            preparedStatement.setString(4, diagnosis);
            preparedStatement.setLong(5, Long.parseLong(ward));
            preparedStatement.setLong(6, Long.parseLong(age));

            int rowsInserted = preparedStatement.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при добавлении пациента", e);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        String sql = "DELETE FROM hometask.patient WHERE id = ?";

        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setLong(1, id);
            int rowsDeleted = preparedStatement.executeUpdate();
            return rowsDeleted > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении пациента с id=" + id, e);
        }
    }

    @Override
    public List<PatientEntity> getByWard(Long ward) {
        List<PatientEntity> patients = new ArrayList<>();
        String sql = "SELECT * FROM hometask.patient WHERE ward = ?";

        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setLong(1, ward);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    patients.add(getParamFromResultSet(resultSet));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при выборке пациентов по палате", e);
        }
        return patients;
    }

    @Override
    public List<PatientEntity> getByDiagnosisAndAge(String diagnosis, Long age) {
        List<PatientEntity> patients = new ArrayList<>();
        String sql = "SELECT * FROM hometask.patient WHERE diagnosis = ? AND age > ?";

        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, diagnosis);
            preparedStatement.setLong(2, age);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    patients.add(getParamFromResultSet(resultSet));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при выборке пациентов по диагнозу и возрасту", e);
        }
        return patients;
    }

    @Override
    public List<PatientEntity> getOlderThanSorted(Long age) {
        List<PatientEntity> patients = new ArrayList<>();
        String sql = "SELECT * FROM hometask.patient WHERE age > ? ORDER BY age DESC";

        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setLong(1, age);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    patients.add(getParamFromResultSet(resultSet));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при выборке пациентов старше " + age, e);
        }
        return patients;
    }

    @Override
    public double getAverageAgeInWard(Long ward) {
        String sql = "SELECT AVG(age) FROM hometask.patient WHERE ward = ?";
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setLong(1, ward);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getDouble(1);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при вычислении среднего возраста", e);
        }
        return 0;
    }

    @Override
    public Long getTotalCount() {
        String sql = "SELECT COUNT(*) FROM hometask.patient";
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            if (resultSet.next()) {
                return resultSet.getLong(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при подсчёте количества пациентов", e);
        }
        return 0L;
    }

    private PatientEntity getParamFromResultSet(ResultSet resultSet) throws SQLException {
        return new PatientEntity(
                resultSet.getLong(1),
                resultSet.getString(2),
                resultSet.getString(3),
                resultSet.getString(4),
                resultSet.getLong(5),
                resultSet.getLong(6)
        );
    }

    public long getMaxId() {
        String sql = "SELECT MAX(id) FROM hometask.patient";

        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                long maxId = rs.getLong(1);
                return maxId + 1;
            } else {
                return 1;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении следующего ID", e);
        }
    }
}
