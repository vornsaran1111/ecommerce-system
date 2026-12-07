package co.mptc.ecommerce.payment.persistence.credithistory.exception;

public class CreditHistoryDataAccessException extends RuntimeException{
    public CreditHistoryDataAccessException(String message){
        super(message);
    }
}
