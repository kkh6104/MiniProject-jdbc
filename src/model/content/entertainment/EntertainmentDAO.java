package model.content.entertainment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.content.ContentDTO;
import util.DBUtil;

public class EntertainmentDAO {

	public List<ContentDTO> showAllEntertainmentsList() {

		List<ContentDTO> allEntertainments = new ArrayList<>();
		String sql = "SELECT * FROM CONTENT RIGHT JOIN ENTERTAINMENT USING(CONTENT_ID)";

		try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql);) {

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				String contentID = rs.getString("CONTENT_ID");
				String title = rs.getString("CONTENT_TITLE");
				int price = rs.getInt("CONTENT_PRICE");
				int ageLimit = rs.getInt("CONTENT_AGE_LIMIT");
				String entertainers = rs.getString("CONTENT_ENTERTAINERS");

				EntertainmentDTO entertainments = new EntertainmentDTO(contentID, title, price, ageLimit, entertainers);
				allEntertainments.add(entertainments);

			}

			rs.close();
			return allEntertainments;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return allEntertainments;

	}

}
