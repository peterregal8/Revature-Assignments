package com.banking;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import com.banking.database.DBConnectionTest;
import com.banking.exception.ExceptionTest;
import com.banking.model.ModelTest;
import com.banking.operations.BankingOperationsTest;
import com.banking.utility.AccountNumberGeneratorTest;
import com.banking.utility.InputUtilityTest;

@Suite
@SelectClasses({
    InputUtilityTest.class,
    AccountNumberGeneratorTest.class,
    ExceptionTest.class,
    ModelTest.class,
    DBConnectionTest.class,
    BankingOperationsTest.class
})
public class MyTestSuite {
}