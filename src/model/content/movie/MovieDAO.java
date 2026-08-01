package model.content.movie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.content.ContentDTO;
import util.DBUtil;

public class MovieDAO {

	public List<ContentDTO> showAllMoviesList() {

		List<ContentDTO> allMovies = new ArrayList<>();
		String sql = "SELECT * FROM CONTENT RIGHT JOIN MOVIE USING(CONTENT_ID)";

		try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql);) {

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				String contentID = rs.getString("CONTENT_ID");
				String title = rs.getString("CONTENT_TITLE");
				int price = rs.getInt("CONTENT_PRICE");
				int ageLimit = rs.getInt("CONTENT_AGE_LIMIT");
				double rating = rs.getDouble("CONTENT_RATING");

				MovieDTO movies = new MovieDTO(contentID, title, price, ageLimit, rating);
				allMovies.add(movies);

			}

			rs.close();
			return allMovies;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return allMovies;

	}
	
	public List<ContentDTO> sortByRating() {
		
		List<ContentDTO> sort = new ArrayList<>();
		String sql = "SELECT * FROM CONTENT RIGHT JOIN MOVIE USING(CONTENT_ID) ORDER BY CONTENT_RATING DESC";

		try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql);) {

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				String contentID = rs.getString("CONTENT_ID");
				String title = rs.getString("CONTENT_TITLE");
				int price = rs.getInt("CONTENT_PRICE");
				int ageLimit = rs.getInt("CONTENT_AGE_LIMIT");
				double rating = rs.getDouble("CONTENT_RATING");

				MovieDTO movies = new MovieDTO(contentID, title, price, ageLimit, rating);
				sort.add(movies);

			}

			rs.close();
			return sort;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return sort;
	}
}
