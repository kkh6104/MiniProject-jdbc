package model.user;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import util.DBUtil;

public class UserDAO {

	public void register(UserDTO currentUser) {

		String sql = "INSERT INTO APP_USER (USER_ID, USER_NAME, USER_AGE, USER_BALANCE) VALUES (?, ?, ?, ?)";

		try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql);) {

			pstmt.setString(1, currentUser.getUserID());
			pstmt.setString(2, currentUser.getName());
			pstmt.setInt(3, currentUser.getAge());
			pstmt.setInt(4, currentUser.getBalance());

			pstmt.executeUpdate();
			// 구현만 시키고 성공/실패 따지는건 2차 과제에서..

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public void reNewal(UserDTO currentUser) {

		String sql = "UPDATE APP_USER SET USER_NAME = ?, USER_AGE = ?, USER_BALANCE = ? WHERE USER_ID = ?";

		try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql);) {

			pstmt.setString(1, currentUser.getName());
			pstmt.setInt(2, currentUser.getAge());
			pstmt.setInt(3, currentUser.getBalance());
			pstmt.setString(4, currentUser.getUserID());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public void deleteUser(UserDTO currentUser) {

		String sql = "DELETE FROM APP_USER WHERE USER_ID = ?";

		try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql);) {

			pstmt.setString(1, currentUser.getUserID());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public UserDTO identify(String userID) {

		String sql = "SELECT * FROM APP_USER WHERE USER_ID = ?";

		try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql);) {

			pstmt.setString(1, userID);

			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				String name = rs.getString("USER_NAME");
				int age = rs.getInt("USER_AGE");
				int balance = rs.getInt("USER_BALANCE");

				UserDTO currentUser = new UserDTO(userID, name, age, balance);
				rs.close();
				return currentUser;
			} else {
				rs.close();
				return null;
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
