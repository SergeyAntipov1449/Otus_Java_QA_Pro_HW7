import com.google.inject.Inject;
import db.DatabaseService;
import extensions.AndroidExtension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.FilterPage;
import pages.LoginPage;
import pages.MyWishlistsPage;
import pages.UsersPage;
import pages.UsersWishesPage;
import pages.UsersWishlistsPage;

@SuppressWarnings("unused")
@ExtendWith(AndroidExtension.class)
public class UserGiftReservationTest {

  @Inject
  private LoginPage loginPage;
  @Inject
  private UsersPage usersPage;
  @Inject
  private UsersWishlistsPage usersWishlistsPage;
  @Inject
  private UsersWishesPage usersWishesPage;
  @Inject
  private FilterPage filterPage;
  @Inject
  private DatabaseService dbService;

  @Inject
  private MyWishlistsPage myWishlistsPage;

  @Test
  void reserveUsersGift() {
    dbService.resetGiftReservation("satest3");
    loginPage
        .login("satest4", "123123");
    myWishlistsPage.tapUsersMenu()
        .openFilter();
    filterPage
        .searchForUser("satest3");
    usersPage
        .clickUser(1);
    usersWishlistsPage
        .tapWishlist(1);
    usersWishesPage
        .reserveGift(1)
        .checkGiftIsReserved(1);
  }
}
