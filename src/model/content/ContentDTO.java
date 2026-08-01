package model.content;

public class ContentDTO {

	protected String contentID;
	protected String title;
	protected int price;
	protected int ageLimit;

	public ContentDTO() {

	}

	public ContentDTO(String contentID, String title, int price, int ageLimit) {
		this.contentID = contentID;
		this.title = title;
		this.price = price;
		this.ageLimit = ageLimit;
	}

	public String getTitle() {
		return title;
	}

	public String getContentID() {
		return contentID;
	}

	public int getPrice() {
		return price;
	}

	public int getAgeLimit() {
		return ageLimit;
	}
	
	@Override
	public String toString() {
		return String.format("컨텐츠 번호 : %s, 제목 : %s, 가격 : %d, 연령제한 : %d", contentID, title, price, ageLimit);
	}
	
}
