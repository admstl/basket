package basketcopie;

import java.sql.*;

public class AccesBd {
	protected  static Connection con=null;
	private static String url;
	public static Connection  getInstance() {
		// reprendre url dans le .ini
		if (con==null)
		{
			try
			{// chargement du driver, librairie mysql connector liée au projet
				Class.forName("com.mysql.jdbc.Driver");
				// connexion utilisateur root ou changer avec votre code utilisateur
				// con=DriverManager.getConnection(Parametre.getUrl(),"root","");
				con=DriverManager.getConnection(Parametre.getUrl(),"root","root");
			}
			// ouverture de la connexion
			catch (ClassNotFoundException e)
			{
				System.out.println(e.getMessage());
				System.out.println("échec driver");
			}
			catch (SQLException e)
			{
				System.out.println(e.getMessage());
				System.out.println("échec de connexion bd ");
			}
		}
		return con;
	}
	//	 fermeture de la connexion
	public static void close(){
		try { 
			con.close();
		}
		catch(Exception e) {e.printStackTrace();
		System.out.println("problème lors de la fermeture");}
	}
}
