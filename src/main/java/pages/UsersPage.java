package pages;

import com.google.inject.Singleton;
import components.content.UsersContent;

@Singleton
public class UsersPage extends AbsBasePage<UsersPage> {

  private final UsersContent usersContent = new UsersContent();

  public void clickUser(int index) {
    usersContent
        .get(index)
        .click();
  }
}
