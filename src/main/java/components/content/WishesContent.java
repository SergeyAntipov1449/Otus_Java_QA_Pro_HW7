package components.content;

import static com.codeborne.selenide.appium.SelenideAppium.$;
import static io.appium.java_client.AppiumBy.id;

import com.codeborne.selenide.SelenideElement;
import components.items.WishItem;


public class WishesContent extends AbsContentComponent<WishesContent> {

  public WishesContent(SelenideElement root) {
    super(root);
    items = root.$$(id("ru.otus.wishlist:id/gift_item"));
  }

  public WishItem get(int index) {
    return new WishItem(items.get(index - 1));
  }
}
