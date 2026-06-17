import com.google.inject.Inject;
import db.DatabaseService;
import extensions.AndroidExtension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.EditWishlistPage;
import pages.LoginPage;
import pages.MyWishlistsPage;

@SuppressWarnings("unused")
@ExtendWith(AndroidExtension.class)
public class WishlistTest {

  @Inject
  private LoginPage loginPage;
  @Inject
  private EditWishlistPage editWishlistPage;
  @Inject
  private MyWishlistsPage myWishlistsPage;
  @Inject
  private DatabaseService dbService;

  @Test
  void createAndEditWishlist() {
    dbService.deleteWishlistsForUser("satest1");
    loginPage
        .login("satest1", "123123");
    String wishlistTitle = "old holiday";
    String wishlistDescription = "old description";
    String newWishlistTitle = "new holiday";
    String newWishlistDescription = "new description";
    myWishlistsPage
        .assertNumberOfWishlists(0)
        .tapAddWishlist();
    editWishlistPage
        .assertEditWishlistTitle("Новый список желаний")
        .editTitle(wishlistTitle)
        .editDescription(wishlistDescription)
        .tapSave();
    myWishlistsPage
        .assertNumberOfWishlists(1)
        .assertWishlistTitle(1, wishlistTitle)
        .assertWishlistSubtitle(1, wishlistDescription)
        .tapEditWishlist(1);
    editWishlistPage
        .assertEditWishlistTitle("Изменить список желаний")
        .editTitle(newWishlistTitle)
        .editDescription(newWishlistDescription)
        .tapSave();
    myWishlistsPage
        .assertNumberOfWishlists(1)
        .assertWishlistTitle(1, newWishlistTitle)
        .assertWishlistSubtitle(1, newWishlistDescription);
  }
}
