package model.content.documentary;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.content.ContentDTO;
import util.DBUtil;

public class DocumentaryDAO {

	public List<ContentDTO> showAllDocuList() {

		List<ContentDTO> allDocus = new ArrayList<>();
		String sql = "SELECT * FROM CONTENT RIGHT JOIN DOCUMENTARY USING(CONTENT_ID)";

		try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql);) {

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				String contentID = rs.getString("CONTENT_ID");
				String title = rs.getString("CONTENT_TITLE");
				int price = rs.getInt("CONTENT_PRICE");
				int ageLimit = rs.getInt("CONTENT_AGE_LIMIT");
				String genre = rs.getString("CONTENT_GENRE");

				DocumentaryDTO docus = new DocumentaryDTO(contentID, title, price, ageLimit, genre);
				allDocus.add(docus);

			}

			rs.close();
			return allDocus;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return allDocus;

	}
	
	public List<ContentDTO> animalDocu() {
		
		List<ContentDTO> animal = new ArrayList<>();
		String sql = "SELECT * FROM CONTENT RIGHT JOIN DOCUMENTARY USING(CONTENT_ID) WHERE CONTENT_GENRE =?";

		try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql);) {
			
			pstmt.setString(1, "동물");
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				String contentID = rs.getString("CONTENT_ID");
				String title = rs.getString("CONTENT_TITLE");
				int price = rs.getInt("CONTENT_PRICE");
				int ageLimit = rs.getInt("CONTENT_AGE_LIMIT");
				String genre = rs.getString("CONTENT_GENRE");

				DocumentaryDTO docus = new DocumentaryDTO(contentID, title, price, ageLimit, genre);
				animal.add(docus);

			}

			rs.close();
			return animal;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return animal;
	}
	
	public List<ContentDTO> humanitiesDocu() {
		
		List<ContentDTO> human = new ArrayList<>();
		String sql = "SELECT * FROM CONTENT RIGHT JOIN DOCUMENTARY USING(CONTENT_ID) WHERE CONTENT_GENRE =?";

		try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql);) {
			
			pstmt.setString(1, "인문학");
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				String contentID = rs.getString("CONTENT_ID");
				String title = rs.getString("CONTENT_TITLE");
				int price = rs.getInt("CONTENT_PRICE");
				int ageLimit = rs.getInt("CONTENT_AGE_LIMIT");
				String genre = rs.getString("CONTENT_GENRE");

				DocumentaryDTO docus = new DocumentaryDTO(contentID, title, price, ageLimit, genre);
				human.add(docus);

			}

			rs.close();
			return human;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return human;
	}
	
	public List<ContentDTO> scienceDocu() {
		
		List<ContentDTO> science = new ArrayList<>();
		String sql = "SELECT * FROM CONTENT RIGHT JOIN DOCUMENTARY USING(CONTENT_ID) WHERE CONTENT_GENRE =?";

		try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql);) {
			
			pstmt.setString(1, "과학");
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				String contentID = rs.getString("CONTENT_ID");
				String title = rs.getString("CONTENT_TITLE");
				int price = rs.getInt("CONTENT_PRICE");
				int ageLimit = rs.getInt("CONTENT_AGE_LIMIT");
				String genre = rs.getString("CONTENT_GENRE");

				DocumentaryDTO docus = new DocumentaryDTO(contentID, title, price, ageLimit, genre);
				science.add(docus);

			}

			rs.close();
			return science;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return science;
	}
}
