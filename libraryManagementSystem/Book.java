package libraryManagementSystem;

public class Book 
{
	private int bookId;
	private String bkTitle;
	private String bkName;
	private String publisher;
	private String auther;
	private int bkNumber;
	private String pubDate;
	
	public Book(int bookId, String bkTitle, String bkName, String publisher, String auther, int bkNumber,
			String pubDate) 
	{
		this.bookId = bookId;
		this.bkTitle = bkTitle;
		this.bkName = bkName;
		this.publisher = publisher;
		this.auther = auther;
		this.bkNumber = bkNumber;
		this.pubDate = pubDate;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getBkTitle() {
		return bkTitle;
	}

	public void setBkTitle(String bkTitle) {
		this.bkTitle = bkTitle;
	}

	public String getBkName() {
		return bkName;
	}

	public void setBkName(String bkName) {
		this.bkName = bkName;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public String getAuther() {
		return auther;
	}

	public void setAuther(String auther) {
		this.auther = auther;
	}

	public int getBkNumber() {
		return bkNumber;
	}

	public void setBkNumber(int bkNumber) {
		this.bkNumber = bkNumber;
	}

	public String getPubDate() {
		return pubDate;
	}

	public void setPubDate(String pubDate) {
		this.pubDate = pubDate;
	}

	@Override
	public String toString() {
		return "Book [bookId=" + bookId + ", bkTitle=" + bkTitle + ", bkName=" + bkName + ", publisher=" + publisher
				+ ", auther=" + auther + ", bkNumber=" + bkNumber + ", pubDate=" + pubDate + "]";
	}
	
	
}
