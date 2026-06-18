package pages;

import com.google.inject.Inject;
import components.AbsPageObject;
import components.NavigationBar;
import components.TopAppBar;

public abstract class AbsBasePage<T extends AbsBasePage<T>> extends AbsPageObject {

  @Inject
  private NavigationBar navigationBar;
  @Inject
  private TopAppBar topAppBar;

  @SuppressWarnings("unchecked")
  public T tapUsersMenu() {
    navigationBar.tapUsersMenu();
    return (T) this;
  }

  public void openFilter() {
    topAppBar.openFilter();
  }
}
