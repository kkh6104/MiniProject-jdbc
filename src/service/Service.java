package service;

import java.util.ArrayList;
import java.util.List;

import model.content.ContentDAO;
import model.content.ContentDTO;
import model.content.documentary.DocumentaryDAO;
import model.content.entertainment.EntertainmentDAO;
import model.content.entertainment.EntertainmentDTO;
import model.content.movie.MovieDAO;
import model.content.movie.MovieDTO;
import model.exception.AgeLimitException;
import model.exception.LackOfBalanceException;
import model.exception.MinusMoneyException;
import model.exception.NotFoundContentsException;
import model.exception.NotIdentifiedException;
import model.user.UserDAO;
import model.user.UserDTO;

public class Service {
	
	private UserDTO currentUser;
	private UserDAO udao;
	private ContentDAO cdao;
	private EntertainmentDAO edao;
	private MovieDAO mdao;
	private DocumentaryDAO ddao;
	

	public String register(String userID, String name, int age) {
		this.currentUser = new UserDTO(userID, name, age, 0);
		udao.register(currentUser);
		return userID;
	}

	public String deleteUser() {
		udao.deleteUser(currentUser);
		return currentUser.getName();

	}

	public String getUserID() {
		return currentUser.getUserID();
	}

	public int getBalance() {
		return currentUser.getBalance();
	}

	public String reName(String name) {
		this.currentUser.setName(name);
		udao.reNewal(currentUser);
		return currentUser.getName();
	}

	public int reAge(int age) {
		this.currentUser.setAge(age);
		udao.reNewal(currentUser);
		return currentUser.getAge();
	}

	public String topup(int money) throws MinusMoneyException {
		if (money <= 0) {
			throw new MinusMoneyException("0원 이하는 충전하실 수 없습니다.");
		}
		this.currentUser.setBalance(currentUser.getBalance() + money);
		udao.reNewal(currentUser);
		return "" + currentUser.getBalance();
	}

	public String identify(String userID) throws NotIdentifiedException {

		this.currentUser = udao.identify(userID);
		if (currentUser == null) {
			throw new NotIdentifiedException("등록하지 않은 아이디 입니다.");
		} else {
			return currentUser.getName();
		}

	}

	public List<ContentDTO> showAllContentsList() {

		return cdao.showAllContentsList();
	}

	public List<ContentDTO> showAllEntertainmentsList() {

		return edao.showAllEntertainmentsList();
	}

	public List<ContentDTO> showAllMoviesList() {

		return mdao.showAllMoviesList();
	}

	public List<ContentDTO> showAllDocuList() {

		return ddao.showAllDocuList();
	}

	public List<ContentDTO> searchByEntertainer(String keyWord) {

		List<ContentDTO> entertainmentContents = edao.showAllEntertainmentsList();
		List<ContentDTO> searchResult = new ArrayList<>();
		for(ContentDTO i : entertainmentContents) {
			if(((EntertainmentDTO)i).getEntertainers().contains(keyWord)) {
				searchResult.add(i);
			}
		}
		
		return searchResult;
	}

	public String streaming(String ContetID)
			throws LackOfBalanceException, AgeLimitException, NotFoundContentsException {

		ContentDTO selectedOne = null;
		for (ContentDTO i : cdao.showAllContentsList()) {
			if ((i.getContentID()).equals(ContetID))
				selectedOne = i;

		}
		if (selectedOne == null)
			throw new NotFoundContentsException("컨텐츠 번호를 잘못 입력하셨습니다.");

		if (selectedOne.getPrice() > currentUser.getBalance()) {
			throw new LackOfBalanceException("잔액이 부족합니다.");
		}

		if (selectedOne.getAgeLimit() > currentUser.getAge()) {
			throw new AgeLimitException("연령 제한보다 어립니다.");
		}

		currentUser.setBalance(currentUser.getBalance() - selectedOne.getPrice());
		udao.reNewal(currentUser);
		return selectedOne.getTitle() + "을(를) 재생하겠습니다.";

	}

	public List<ContentDTO> sortByRating() {
		
		return mdao.sortByRating();
	}

	public List<ContentDTO> animalDocu() {

		return ddao.animalDocu();
	}

	public List<ContentDTO> humanitiesDocu() {

		return ddao.humanitiesDocu();
	}

	public List<ContentDTO> scienceDocu() {

		return ddao.scienceDocu();
	}

	public String showMyInfo() {
		return currentUser.toString();
	}

}
