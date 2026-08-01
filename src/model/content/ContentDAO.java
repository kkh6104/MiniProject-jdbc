package model.content;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import util.DBUtil;

public class ContentDAO {

	public List<ContentDTO> showAllContentsList() {

		String sql = "SELECT * FROM CONTENT";
		List<ContentDTO> allContents = new ArrayList<>();

		try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql);) {

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				String contentID = rs.getString("CONTENT_ID");
				String title = rs.getString("CONTENT_TITLE");
				int price = rs.getInt("CONTENT_PRICE");
				int ageLimit = rs.getInt("CONTENT_AGE_LIMIT");

				ContentDTO contents = new ContentDTO(contentID, title, price, ageLimit);
				allContents.add(contents);

			}

			rs.close();
			return allContents;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return allContents;

	}

}
