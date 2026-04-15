// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.helper;

import net.minecraft.nbt.NBTTagCompound;

public class CraftCheck
{
    private static final CraftCheck SUCCESS;
    private static final CraftCheck PARTIAL_SUCCESS;
    private static final CraftCheck INVALID_SKIP;
    private final ResultType type;
    private final String unlocalizedMessage;
    
    protected CraftCheck(final ResultType type, final String unlocalizedMessage) {
        this.type = type;
        this.unlocalizedMessage = unlocalizedMessage;
    }
    
    public static CraftCheck success() {
        return CraftCheck.SUCCESS;
    }
    
    public static CraftCheck partialSuccess() {
        return CraftCheck.PARTIAL_SUCCESS;
    }
    
    public static CraftCheck skipComponent() {
        return CraftCheck.INVALID_SKIP;
    }
    
    public static CraftCheck failure(final String unlocMessage) {
        return new CraftCheck(ResultType.FAILURE_MISSING_INPUT, unlocMessage);
    }
    
    public ResultType getType() {
        return this.type;
    }
    
    public String getUnlocalizedMessage() {
        return this.unlocalizedMessage;
    }
    
    public boolean isSuccess() {
        return this.type == ResultType.SUCCESS;
    }
    
    public boolean isInvalid() {
        return this.type == ResultType.INVALID_SKIP;
    }
    
    public NBTTagCompound serialize() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("type", this.type.ordinal());
        tag.func_74778_a("message", this.unlocalizedMessage);
        return tag;
    }
    
    public static CraftCheck deserialize(final NBTTagCompound tag) {
        final ResultType type = ResultType.values()[tag.func_74762_e("type")];
        final String unlocMessage = tag.func_74779_i("message");
        return new CraftCheck(type, unlocMessage);
    }
    
    static {
        SUCCESS = new CraftCheck(ResultType.SUCCESS, "");
        PARTIAL_SUCCESS = new CraftCheck(ResultType.PARTIAL_SUCCESS, "");
        INVALID_SKIP = new CraftCheck(ResultType.INVALID_SKIP, "");
    }
    
    public enum ResultType
    {
        SUCCESS, 
        PARTIAL_SUCCESS, 
        FAILURE_MISSING_INPUT, 
        INVALID_SKIP;
    }
}
