import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class CheckIsAdultTest {

    private final int age;
    private final boolean result;

    public CheckIsAdultTest(int age, boolean result) {
        this.age = age;
        this.result = result;
    }

    @Parameterized.Parameters
    public static Object[][] getTextData() {
        return new Object[][]{
                {17, false}, // меньше 18
                {18, true},  // ровно 18
                {19, true},  // больше 18
                {21, true}   // 21 год (учитываем разные страны)
        };
    }

    @Test
    public void checkIsAdultWhenAgeThenResult() {
        Program program = new Program();
        boolean isAdult = program.checkIsAdult(age);
        assertEquals(
                "Ошибка для возраста " + age + ": ожидалось " + result + ", но получено " + isAdult,
                result,
                isAdult
        );
    }
}
