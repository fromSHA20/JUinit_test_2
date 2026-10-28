package New;

import com.example.Person;

import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class AssertjTest {
    @Test
    public void assertjtest(){
        Person person = new Person("YraTri","qwerty");
        //AssertThat - это проверка поля вводимых данных, as- предаем данные которые нужно сравнить с полученым результатом.
        //SoftAssertions - это команда проверок, если во время проверок хотябы один из assertThat, то ТЕСТ не падает и доводит Тест до конца, и он падает.
        //
        SoftAssertions.assertSoftly(softAssertions ->{
            softAssertions.assertThat(person.username).as("Проверка имени user");
            softAssertions.assertThat(person.userpass).isNotBlank();

        } );
        assertThat(person.username).as("Проверка имени пользователя").isEqualTo("Yra");

    }

}
