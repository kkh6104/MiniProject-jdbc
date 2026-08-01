package control;

import java.util.List;

import model.content.ContentDTO;
import model.exception.AgeLimitException;
import model.exception.LackOfBalanceException;
import model.exception.MinusMoneyException;
import model.exception.NotFoundContentsException;
import model.exception.NotIdentifiedException;
import model.exception.WrongDataException;
import service.Service;
import view.ConsoleView;

public class Controller {

	private Service sv;
	private ConsoleView view;

	public Controller() {
	}

	public Controller(ConsoleView view) {
		this.view = view;
		try {
			this.sv = new Service();
		} catch (WrongDataException e) {
			view.printError(e.getMessage());
			System.exit(0);
		}

	}

	public String register(String id, String name, int age) {
		return sv.register(id, name, age);
	}

	public String deleteUser() {
		return sv.deleteUser();
	}

	public String identify(String UserID) {
		try {
			return sv.identify(UserID);
		} catch (NotIdentifiedException e) {
			view.printError(e.getMessage());
			return null;
		}
	}

	public String getUserID() {
		return sv.getUserID();
	}

	public List<ContentDTO> showAllContentsList() {

		return sv.showAllContentsList();
	}

	public List<ContentDTO> showAllEntertainmentsList() {

		return sv.showAllEntertainmentsList();
	}

	public List<ContentDTO> searchByEntertainer(String keyWord) {

		return sv.searchByEntertainer(keyWord);
	}

	public String streaming(String ContetID) {
		try {
			return (sv.streaming(ContetID));
		} catch (LackOfBalanceException | AgeLimitException | NotFoundContentsException e) {
			return e.getMessage();
		}
	}

	public List<ContentDTO> showAllMoviesList() {

		return sv.showAllMoviesList();
	}

	public List<ContentDTO> sortByRating() {
		return sv.sortByRating();
	}

	public List<ContentDTO> showAllDocuList() {

		return sv.showAllDocuList();
	}

	public List<ContentDTO> animalDocu() {

		return sv.animalDocu();
	}

	public List<ContentDTO> humanitiesDocu() {

		return sv.humanitiesDocu();
	}

	public List<ContentDTO> scienceDocu() {

		return sv.scienceDocu();
	}

	public String showMyInfo() {
		return sv.showMyInfo();
	}

	public String reName(String name) {
		return sv.reName(name);
	}

	public int reAge(int age) {
		return sv.reAge(age);
	}

	public int getBalance() {
		return sv.getBalance();
	}

	public String topup(int money) {
		try {
			return sv.topup(money);
		} catch (MinusMoneyException e) {
			return null;
		}
	}
}
