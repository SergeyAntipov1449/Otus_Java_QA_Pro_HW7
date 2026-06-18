package components.items;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static io.appium.java_client.AppiumBy.id;

import com.codeborne.selenide.SelenideElement;

public class WishItem extends AbsItemComponent<WishItem> {

  private final SelenideElement price;
  private final SelenideElement reserveToggle;

  public WishItem(SelenideElement root) {
    super(root);
    title = root.$(id("ru.otus.wishlist:id/title"));
    subtitle = root.$(id("ru.otus.wishlist:id/subtitle"));
    editButton = root.$(id("ru.otus.wishlist:id/edit_button"));
    price = root.$(id("ru.otus.wishlist:id/price"));
    reserveToggle = root.$(id("ru.otus.wishlist:id/reserved"));
  }

  public void assertPriceEqualsTo(String value) {
    price.shouldHave(text(value).because("Price is not as expected"));
  }
  public WishItem tapReserve() {
    reserveToggle
        .shouldBe(visible)
        .click();
    return this;
  }

  public void assertIsReserved() {
    reserveToggle
        .shouldHave(attribute("checked", "true"));
  }

  public void assertIsNotReserved() {
    reserveToggle
        .shouldHave(attribute("checked", "false"));
  }
}