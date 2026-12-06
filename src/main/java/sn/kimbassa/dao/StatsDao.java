package sn.kimbassa.dao;
import sn.kimbassa.model.Stat;
import java.sql.SQLException;
import java.util.List;
public interface StatsDao {
    List<Stat> topBorrowedBooks(int limit) throws SQLException;
    List<Stat> loansByCategory() throws SQLException;
    List<Stat> topStudents(int limit) throws SQLException;
    double occupancyRate() throws SQLException;
}
