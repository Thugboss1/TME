// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.suffixtree;

class Edge
{
    private String label;
    private final Node dest;
    
    public String getLabel() {
        return this.label;
    }
    
    public void setLabel(final String label) {
        this.label = label;
    }
    
    public Node getDest() {
        return this.dest;
    }
    
    public Edge(final String label, final Node dest) {
        this.label = label;
        this.dest = dest;
    }
    
    @Override
    public String toString() {
        return "Edge: " + this.label;
    }
}
