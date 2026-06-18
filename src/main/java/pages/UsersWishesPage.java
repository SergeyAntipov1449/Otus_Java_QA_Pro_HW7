package pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.appium.SelenideAppium.$;
import static org.openqa.selenium.By.id;

import com.google.inject.Singleton;
import components.content.WishesContent;
import components.items.WishItem;

@Singleton
public class UsersWishesPage extends AbsBasePage<UsersWishesPage> {

  private final WishesContent wishesContent =
      new WishesContent($(id("ru.otus.wishlist:id/gifts")));

  public UsersWishesPage reserveGift(int index) {
    getWishItem(index).tapReserve();
    return this;
  }

  public void checkGiftIsReserved(int index) {
    getWishItem(index).assertIsReserved();
  }

  private WishItem getWishItem(int index) {
    return wishesContent.get(index).shouldBe(visible);
  }
}
