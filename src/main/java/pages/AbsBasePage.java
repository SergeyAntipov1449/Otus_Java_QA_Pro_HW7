package pages;

import com.google.inject.Inject;
import components.AbsPageObject;
import components.NavigationBar;
import components.TopAppBar;

public abstract class AbsBasePage extends AbsPageObject {

  @Inject
  private NavigationBar navigationBar;
  @Inject
  private TopAppBar topAppBar;

  public AbsBasePage tapUsersMenu() {
    navigationBar.tapUsersMenu();
    return this;
  }

  public void openFilter() {
    topAppBar.openFilter();
  }
}
