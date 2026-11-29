package task3;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.List;
import java.util.Objects;

class TrakingWriter extends BufferedWriter{
    private List<String> list;
    TrakingWriter(Writer writer, List<String> closeOrder){
        super(writer);
        this.list = Objects.requireNonNull(closeOrder);
    }
    @Override
    public void close() throws IOException {
        super.close();
        list.add("writer");
    }
}