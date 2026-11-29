package task3;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.List;
import java.util.Objects;

class TrakingReader extends BufferedReader {
    private List<String> list;
    TrakingReader(Reader reader, List<String> closeOrder){
        super(reader);
        this.list = Objects.requireNonNull(closeOrder);
    }
    @Override
    public void close() throws IOException {
        super.close();
        list.add("reader");
    }
}
