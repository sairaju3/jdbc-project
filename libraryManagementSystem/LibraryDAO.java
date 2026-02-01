package libraryManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class LibraryDAO 
{
	public void addBook(Book b)
	{
		try
		{
			Connection con = DBConnection.getConnection();
			String sql = "INSERT INTO book VALUES(?,?,?,?,?,?,?)";
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setInt(1, b.getBookId());
			ps.setString(2, b.getBkTitle());
			ps.setString(3, b.getBkName());
			ps.setString(4, b.getAuther());
			ps.setString(5, b.getPublisher());
			ps.setInt(6, b.getBkNumber());
			ps.setString(7, b.getPubDate());
			
			ps.executeUpdate();
			System.out.println("Book Added");
			
			con.close();
		}
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
	}
	public void viewBook()
	{
		try {
			
			Connection con = DBConnection.getConnection();
			String sql="SELECT * FROM book";
			Statement st=con.createStatement();
			ResultSet res=st.executeQuery(sql);
			
			while(res.next())
			{
				System.out.println("----------------View Books------------------");
				System.out.println("Book Id : "+res.getInt(1)+" \nBook Title : "+res.getString(2)+" \nBook Name : "+res.getString(3)+"\nAuther : "+res.getString(4)+"\nPublisher : "+res.getString(5)+"\nBook Number : "+res.getInt(6)+"\nPublished Date "+res.getString(7));
				System.out.println("----------------------------------");
			}
			
			con.close();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public void searchBook(int bookId)
	{
		try {
			
			Connection con = DBConnection.getConnection();
			String sql = "SELECT * FROM book WHERE bookId= ? ";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, bookId);
			
			ResultSet res = ps.executeQuery();
			
			if(res.next())
			{
				System.out.println("------------------Search Book-----------------");
				System.out.println("Book Id : "+res.getInt(1)+" \nBook Title : "+res.getString(2)+" \nBook Name : "+res.getString(3)+"\nAuther : "+res.getString(4)+"\nPublisher : "+res.getString(5)+"\nBook Number : "+res.getInt(6)+"\nPublished Date "+res.getString(7));
				System.out.println("----------------------------------");
			}
			else
			{
				System.out.println("Book Not Found");
			}
			con.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void updateBook(Book b)
	{
		try {
			Connection con = DBConnection.getConnection();
			String sql = "UPDATE book SET bkTitle= ?, bkName= ? , auther= ? ,publisher=?,bkNumber=?,pubDate= ? WHERE bookId=?";
			PreparedStatement ps = con.prepareStatement(sql);
			
		
			ps.setString(1, b.getBkTitle());
			ps.setString(2, b.getBkName());
			ps.setString(3, b.getAuther());
			ps.setString(4, b.getPublisher());
			ps.setInt(5, b.getBkNumber());
			ps.setString(6, b.getPubDate());
			ps.setInt(7, b.getBookId());
			
			ps.executeUpdate();
			System.out.println("Book Updated");
			
			con.close();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void deleteBook(int bookId)
	{
		try {
			Connection con = DBConnection.getConnection();
			String sql = "DELETE FROM book WHERE bookId= ? ";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, bookId);
			
			ps.executeUpdate();
			System.out.println("Book Deleted");
			con.close();
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
}
