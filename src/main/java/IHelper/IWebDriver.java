package IHelper;

import java.time.Duration;

public interface IWebDriver {
	
	void get(String url);
	void to(String url);
	String getTitle();
	String getCurrentUrl();
	void back();
	void forward();
	void minimize();
	void maximize();
	void refresh();
	void fullScreen();
	void implicitlyWait(Duration duration);
	void pageLoadTimeout(Duration duration);
	void deleteAllCookies();
	void close();
	void quit();

}
