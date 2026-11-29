package com.finance.service;
import com.finance.exception.InvalidAmountException;
import com.finance.model.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
class FinanceServiceTest {
 private final FinanceService service=new FinanceService();
 @Test void transactionKeepsExactDecimalAmount(){Transaction t=new Transaction(1,1,"Food",new BigDecimal("10.01"),LocalDate.now(),"test");assertEquals(new BigDecimal("10.01"),t.getAmount());}
 @Test void rejectsZeroAndNegativeTransactionAmountsBeforeDatabaseAccess(){for(String amount:new String[]{"0.00","-0.01"}){Transaction t=new Transaction(0,1,"Food",new BigDecimal(amount),LocalDate.now(),"test");assertThrows(InvalidAmountException.class,()->service.addTransaction(t));}}
 @Test void goalProgressUsesDecimalValues(){Goal g=new Goal(1,1,"Trip",new BigDecimal("3.00"),new BigDecimal("1.00"),LocalDate.now());assertEquals(33.33,g.getProgress(),0.001);}
 @Test void rejectsSavedAmountAboveGoalTarget(){Goal g=new Goal(0,1,"Trip",new BigDecimal("100"),new BigDecimal("101"),LocalDate.now());assertThrows(InvalidAmountException.class,()->service.addGoal(g));}
}
