import org.postgresql.*;
import java.sql.*;
public class JDBCConnection {
    public static void main(String[] args) throws Exception{
        /*
            1. import
            2. load and register
            3. create connection
            4. create statement
            5. execute
            6. close
         */
        int id=8;
        String name="ramu";
        int marks=56;
        Class.forName("org.postgresql.Driver");
        String url="jdbc:postgresql://localhost:5432/postgres";
        String uname="postgres";
        String pass="1111";
        String sql ="SELECT * FROM student ORDER BY id ASC";  //getting the table results
        String sql1 ="INSERT INTO student VALUES("+id+", '"+name+"',"+marks+")";  //inserting the values
        String sql2 ="UPDATE student set name='Venky' where name='VENKY' ";
        String sql3="DELETE FROM student WHERE id=7";
        String sql4="INSERT INTO student VALUES(?,?,?)";

        Connection con=DriverManager.getConnection(url,uname,pass);
        System.out.println("Connection established");
//        PreparedStatement st=con.prepareStatement(sql4);
//        st.setInt(1, id);
//        st.setString(2, name);
//        st.setInt(3, marks);
//        st.executeQuery();

        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery(sql);
//        rs.next();
//        String name=rs.getString("name");
//        System.out.println("name of the student: "+name);
        while (rs.next()){
            System.out.print(rs.getInt(1)+" - ");
            System.out.print(rs.getString(2)+" - ");
            System.out.println(rs.getInt(3));
        }
//        System.out.println(rs.next());

    }
}
