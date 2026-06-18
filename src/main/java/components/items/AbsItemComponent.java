package components.items;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

import com.codeborne.selenide.SelenideElement;
import components.AbsComponent;

public abstract class AbsItemComponent<T extends AbsItemComponent<T>> extends AbsComponent<T> {

  public AbsItemComponent(SelenideElement root) {
    super(root);
  }

  protected SelenideElement title;
  protected SelenideElement subtitle;
  protected SelenideElement editButton;


  public void assertTitleEqualsTo(String value) {
    title.shouldHave(text(value).because("Title is not as expected"));
  }

  public void assertSubtitleEqualsTo(String value) {
    subtitle.shouldHave(text(value).because("Subtitle is not as expected"));
  }

  public void tapEdit() {
    editButton
        .shouldBe(visible)
        .click();
  }
}