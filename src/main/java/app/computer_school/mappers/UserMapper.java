package app.computer_school.mappers;

import app.computer_school.models.User;
import app.computer_school.system.database.IModelMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class UserMapper implements IModelMapper<User> {
    @Override
    public User fromResultSet(ResultSet rs) throws SQLException {
        User user = new User();

        user.setId(rs.getLong("id"));
        user.getFirstname(rs.getString("Firstname"));
        user.setLastname(rs.getString("lastname"));
        user.setMiddlename(rs.getString("middname"));
        user.setEmail(rs.getString("imail"));
        user.setPhone(rs.getString("phone"));





        user.setBitrthDate(rs.getString(bitrth));
        user.setMiddlaname(rs.getString(middlaname));



        return user;
    }

    @Override
    public Object[] toValuesArray(User model) {
        return new Object[]{model.getBitrthDate()};
    }

    @Override
    public String[] getColumnNames() {
        return new String[0];
    }

    @Override
    public String getTableName() {
        return "";
    }

    @Override
    public String getIdColumn() {
        return "";
    }

    @Override
    public Object getIdValue(User model) {
        return null;
    }

    @Override
    public void setIdValue(User model, Object id) {

    }
}
