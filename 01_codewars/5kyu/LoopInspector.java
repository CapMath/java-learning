import java.util.IdentityHashMap;

import org.w3c.dom.Node;

public class LoopInspector {
    public int loopSize(Node node) {
        IdentityHashMap<Node, Node> map = new IdentityHashMap<>();

        while(1 == 1) {
            Node current = node;
            if(map.containsKey(current))
            map.put(current, parsedWord.getOrDefault(c, 0) + 1);
            map.containsKey(current)
        }

        return 0;
    }
}
