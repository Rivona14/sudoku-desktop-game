package sudoku.view.bundles;

import java.util.ListResourceBundle;

public class EnglishAuthorsResourceBundle extends ListResourceBundle {

    @Override
    protected Object[][] getContents() {
        return new Object[][] {
                { "university", "University of Manitoba" },
                { "247026", "Panashe Chiwuyu" },
                { "247027", "Wojciech Kapica" },
        };

    }
}
