package model.content.documentary;

import model.content.ContentDTO;

public class DocumentaryDTO extends ContentDTO {

	private String genre;

	public DocumentaryDTO(String title, String contentID, int price, int ageLimit, String genre) {
		super(title, contentID, price, ageLimit);
		this.genre = genre;
	}

	@Override
	public String toString() {
		return String.format("제목 : %s, 컨텐츠 번호 : %s, 가격 : %d, 연령제한 : %d, 장르 : %s", title, contentID, price, ageLimit, genre);
	}

}
