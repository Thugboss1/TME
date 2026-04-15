// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.render;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScaledResolution;
import java.util.HashMap;
import java.util.Map;

@Deprecated
public class RenderingStatus
{
    public final ProgressState progressState;
    private int screenWidth;
    private int screenHeight;
    private double seconds;
    public final Map<String, Object> tempVariables;
    public final Map<String, Object> definedVariables;
    
    public RenderingStatus(final int width, final int height) {
        this.seconds = 0.0;
        this.tempVariables = new HashMap<String, Object>();
        this.definedVariables = new HashMap<String, Object>();
        this.progressState = new ProgressState();
        this.screenWidth = width;
        this.screenHeight = height;
    }
    
    public void tick(final ScaledResolution res, final double addedTime) {
        this.seconds += addedTime;
        this.screenWidth = res.func_78326_a();
        this.screenHeight = res.func_78328_b();
    }
    
    public double getSeconds() {
        return this.seconds;
    }
    
    public int getScreenWidth() {
        return this.screenWidth;
    }
    
    public int getScreenHeight() {
        return this.screenHeight;
    }
    
    public static class FieldState<T>
    {
        public final T field;
        private double start;
        private double end;
        
        public static <T> FieldState<T> getEmptyState() {
            return new FieldState<T>(null).end(0.0);
        }
        
        public FieldState(final T field) {
            this(field, -1.0);
        }
        
        public FieldState(final T field, final double now) {
            this.field = field;
            this.start = now;
            this.end = -1.0;
        }
        
        public FieldState<T> start(final double now) {
            this.start = now;
            return this;
        }
        
        public FieldState<T> end(final double now) {
            if (this.start == -1.0) {
                this.start = now;
            }
            this.end = now;
            return this;
        }
        
        private double getLength(final double now) {
            return (this.end == -1.0) ? (now - this.start) : (this.end - this.start);
        }
        
        private double getEndDiff(final double now) {
            return (this.end == -1.0) ? -1.0 : (now - this.end);
        }
        
        private double getStartDiff(final double now) {
            return (this.start == -1.0) ? -1.0 : (now - this.start);
        }
    }
    
    public static class ChangingField<T>
    {
        private final List<FieldState<T>> history;
        private int current;
        
        public ChangingField() {
            this.history = new ArrayList<FieldState<T>>();
            this.current = -1;
        }
        
        public void changeField(final T field, final double now) {
            this.addFuture(field);
            this.moveOn(now);
        }
        
        public void endCurrent(final double now) {
            if (this.current != -1) {
                final FieldState<T> currentField = this.history.get(this.current);
                currentField.end(now);
            }
        }
        
        public void moveOn(final double now) {
            this.endCurrent(now);
            if (this.history.size() == this.current + 1) {
                return;
            }
            ++this.current;
            this.history.get(this.current).start(now);
        }
        
        public void addFuture(final T field) {
            this.history.add(new FieldState<T>(field));
        }
        
        private FieldState<T> getChanged(final int diff) {
            if (this.current + diff < 0) {
                return FieldState.getEmptyState();
            }
            if (this.current + diff > this.history.size()) {
                return FieldState.getEmptyState();
            }
            return this.history.get(this.current + diff);
        }
        
        public T getCurrent() {
            return this.getCurrentDiff(0);
        }
        
        public T getCurrentDiff(final int diff) {
            return this.getChanged(diff).field;
        }
        
        public double getLength(final int diff, final double now) {
            return this.getChanged(diff).getLength(now);
        }
        
        public double getStartDiff(final int diff, final double now) {
            return this.getChanged(diff).getStartDiff(now);
        }
        
        public double getEndDiff(final int diff, final double now) {
            return this.getChanged(diff).getEndDiff(now);
        }
        
        public boolean hasMore() {
            return this.current + 1 < this.history.size();
        }
    }
    
    public static class ProgressPair
    {
        public final String status;
        public final double percentage;
        
        public ProgressPair(final String status, final double percentage) {
            if (status == null) {
                throw new IllegalArgumentException("Cannot have an empty progress!");
            }
            if (percentage < 0.0 || percentage > 1.0) {
                new IllegalArgumentException("Percentage should be between 0 and 1! (was " + percentage + ")").printStackTrace();
            }
            this.status = status;
            this.percentage = percentage;
        }
    }
    
    public static class ProgressState
    {
        private final ChangingField<ProgressPair> progress;
        private final ChangingField<ProgressState> children;
        
        public ProgressState() {
            this.progress = new ChangingField<ProgressPair>();
            this.children = new ChangingField<ProgressState>();
        }
        
        public void changeFieldProgress(final ProgressPair field, final double now) {
            this.progress.changeField(field, now);
        }
        
        public void endCurrentProgress(final double now) {
            this.progress.endCurrent(now);
        }
        
        public void moveProgressOn(final double now) {
            this.progress.moveOn(now);
        }
        
        public void addFutureProgress(final ProgressPair field) {
            this.progress.addFuture(field);
        }
        
        public boolean hasMoreProgress() {
            return this.progress.hasMore();
        }
        
        public ProgressPair getCurrentProgress() {
            return this.progress.getCurrent();
        }
        
        public double getLength(final int diff, final double now) {
            return this.progress.getLength(diff, now);
        }
        
        public double getStartDiff(final int diff, final double now) {
            return this.progress.getStartDiff(diff, now);
        }
        
        public double getEndDiff(final int diff, final double now) {
            return this.progress.getEndDiff(diff, now);
        }
        
        public void pushChild(final ProgressPair startingPair, final double now) {
            this.popChild(now);
            final ProgressState child = new ProgressState();
            child.changeFieldProgress(startingPair, now);
            this.children.changeField(child, now);
        }
        
        public void popChild(final double now) {
            final ProgressState prevChild = this.children.getCurrent();
            if (prevChild == null) {
                return;
            }
            while (prevChild.progress.hasMore()) {
                prevChild.progress.moveOn(now);
            }
        }
        
        public ProgressState getCurrentChild() {
            return this.getCurrentChild(0);
        }
        
        public ProgressState getCurrentChild(final int diff) {
            return this.children.getCurrentDiff(diff);
        }
        
        public boolean hasMoreChildren() {
            return this.children.hasMore();
        }
    }
}
