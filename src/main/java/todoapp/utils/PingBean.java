package todoapp.utils;

import jakarta.annotation.Resource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PingBean {
    @Resource(lookup = "jdbc/MySqlDS")
    private DataSource ds;

    public String ping() {
        try (Connection c = ds.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT NOW()");
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getString(1) : "(no result)";
        } catch (Exception e) {
            e.printStackTrace();
            return "(error)";
        }
    }
}
