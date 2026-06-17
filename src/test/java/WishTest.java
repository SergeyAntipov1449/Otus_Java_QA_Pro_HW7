import com.google.inject.Inject;
import db.DatabaseService;
import extensions.AndroidExtension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.EditWishPage;
import pages.LoginPage;
import pages.MyWishlistsPage;
import pages.WishesPage;

@SuppressWarnings("unused")
@ExtendWith(AndroidExtension.class)
public class WishTest {

  @Inject
  private LoginPage loginPage;
  @Inject
  private MyWishlistsPage myWishlistsPage;
  @Inject
  private WishesPage wishesPage;
  @Inject
  private EditWishPage editWishPage;
  @Inject
  private DatabaseService dbService;

  @Test
  void createAndEditWish() {
    dbService.deleteGiftsForUser("satest2");
    loginPage
        .login("satest2", "123123");
    String wishTitle = "old present";
    String wishDescription = "old desc";
    String wishPrice = "100";
    String newWishTitle = "new present";
    String newWishDescription = "new desc";
    String newWishPrice = "200";
    myWishlistsPage
        .tapWishlist(1);
    wishesPage
        .assertNumberOfWishes(0)
        .tapAddWish();
    editWishPage
        .editTitle(wishTitle)
        .editDescription(wishDescription)
        .editPrice(wishPrice)
        .tapSave();
    wishesPage
        .assertNumberOfWishes(1)
        .assertWishTitle(1, wishTitle)
        .assertWishSubtitle(1, wishDescription)
        .assertWishPrice(1, wishPrice)
        .tapEditWish(1);
    editWishPage
        .editTitle(newWishTitle)
        .editDescription(newWishDescription)
        .editPrice(newWishPrice)
        .tapSave();
    wishesPage
        .assertNumberOfWishes(1)
        .assertWishTitle(1, newWishTitle)
        .assertWishSubtitle(1, newWishDescription)
        .assertWishPrice(1, newWishPrice);
  }
}
