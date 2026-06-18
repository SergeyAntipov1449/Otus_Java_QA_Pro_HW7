package components;

import static com.codeborne.selenide.Condition.visible;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebElementCondition;
import lombok.AllArgsConstructor;

@SuppressWarnings("unchecked")
@AllArgsConstructor
public abstract class AbsComponent<T extends AbsComponent<T>> extends AbsPageObject {

  protected final SelenideElement root;

  public T shouldBe(WebElementCondition... condition) {
    root.shouldBe(condition);
    return (T) this;
  }

  public void click() {
    root.shouldBe(visible).click();
  }
}