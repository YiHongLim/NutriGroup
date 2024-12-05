package com.example.loginscreen;

import android.widget.ListView;

import androidx.test.espresso.NoMatchingViewException;
import androidx.test.espresso.ViewAssertion;
import android.view.View;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.greaterThan;

public class ListViewItemCountAssertion implements ViewAssertion {
    private final org.hamcrest.Matcher<? super Integer> matcher;

    public ListViewItemCountAssertion(org.hamcrest.Matcher<? super Integer> matcher) {
        this.matcher = matcher;
    }

    @Override
    public void check(View view, NoMatchingViewException noViewFoundException) {
        ListView listView = (ListView) view;
        int itemCount = listView.getAdapter().getCount();
        assertThat("ListView should have more than 0 items", itemCount, matcher);
    }
}
