import java.util.Objects;

public final class EmailAdress {

    private final String value;

    public EmailAdress(String mail) {
        if(mail == null || mail.isBlank()) {
            throw new IllegalArgumentException("Mail is required.");
        }
        if(!mail.contains("@")) {
            throw new IllegalArgumentException("Mail needs to contain an @ sign.");
        }

        value = mail.strip().toLowerCase();
    }

    @Override
    public boolean equals(Object other) {
        if(this == other) {
            return true;
        }

        if (other == null || getClass() != other.getClass()) {
            return false;
        }

        EmailAdress otherMail = (EmailAdress) other;

        return value.equals(otherMail.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
