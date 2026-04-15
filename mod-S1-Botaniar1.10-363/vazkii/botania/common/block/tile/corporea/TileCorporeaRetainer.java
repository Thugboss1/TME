// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.corporea;

import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.corporea.InvWithLocation;
import vazkii.botania.api.corporea.ICorporeaSpark;
import vazkii.botania.api.corporea.ICorporeaRequestor;
import vazkii.botania.api.corporea.CorporeaHelper;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.common.block.tile.TileMod;

public class TileCorporeaRetainer extends TileMod
{
    private static final String TAG_PENDING_REQUEST = "pendingRequest";
    private static final String TAG_REQUEST_X = "requestX";
    private static final String TAG_REQUEST_Y = "requestY";
    private static final String TAG_REQUEST_Z = "requestZ";
    private static final String TAG_REQUEST_TYPE = "requestType";
    private static final String TAG_REQUEST_CONTENTS = "requestContents";
    private static final String TAG_REQUEST_STACK = "requestStack";
    private static final String TAG_REQUEST_COUNT = "requestCount";
    private static final int REQUEST_NULL = 0;
    private static final int REQUEST_ITEMSTACK = 1;
    private static final int REQUEST_STRING = 2;
    boolean pendingRequest;
    BlockPos requestPos;
    Object request;
    int requestCount;
    int compValue;
    
    public TileCorporeaRetainer() {
        this.pendingRequest = false;
        this.requestPos = BlockPos.field_177992_a;
    }
    
    public void setPendingRequest(final BlockPos pos, final Object request, final int requestCount) {
        if (this.pendingRequest) {
            return;
        }
        this.requestPos = pos;
        this.request = request;
        this.requestCount = requestCount;
        this.pendingRequest = true;
        this.compValue = CorporeaHelper.signalStrengthForRequestSize(requestCount);
        this.field_145850_b.func_175666_e(this.func_174877_v(), this.field_145850_b.func_180495_p(this.func_174877_v()).func_177230_c());
    }
    
    public int getComparatorValue() {
        return this.compValue;
    }
    
    public boolean hasPendingRequest() {
        return this.pendingRequest;
    }
    
    public void fulfilRequest() {
        if (!this.hasPendingRequest()) {
            return;
        }
        final ICorporeaSpark spark = CorporeaHelper.getSparkForBlock(this.field_145850_b, this.requestPos);
        if (spark != null) {
            final InvWithLocation inv = spark.getSparkInventory();
            if (inv != null && inv.world.func_175625_s(inv.pos) instanceof ICorporeaRequestor) {
                final ICorporeaRequestor requestor = (ICorporeaRequestor)inv.world.func_175625_s(inv.pos);
                requestor.doCorporeaRequest(this.request, this.requestCount, spark);
                this.pendingRequest = false;
                this.compValue = 0;
                this.field_145850_b.func_175666_e(this.func_174877_v(), this.field_145850_b.func_180495_p(this.func_174877_v()).func_177230_c());
            }
        }
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        super.writePacketNBT(cmp);
        cmp.func_74757_a("pendingRequest", this.pendingRequest);
        cmp.func_74768_a("requestX", this.requestPos.func_177958_n());
        cmp.func_74768_a("requestY", this.requestPos.func_177956_o());
        cmp.func_74768_a("requestZ", this.requestPos.func_177952_p());
        int reqType = 0;
        if (this.request != null) {
            reqType = ((this.request instanceof String) ? 2 : 1);
        }
        cmp.func_74768_a("requestType", reqType);
        switch (reqType) {
            case 2: {
                cmp.func_74778_a("requestContents", (String)this.request);
                break;
            }
            case 1: {
                final NBTTagCompound cmp2 = ((ItemStack)this.request).func_77955_b(new NBTTagCompound());
                cmp.func_74782_a("requestStack", (NBTBase)cmp2);
                break;
            }
        }
        cmp.func_74768_a("requestCount", this.requestCount);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        super.readPacketNBT(cmp);
        this.pendingRequest = cmp.func_74767_n("pendingRequest");
        final int x = cmp.func_74762_e("requestX");
        final int y = cmp.func_74762_e("requestY");
        final int z = cmp.func_74762_e("requestZ");
        this.requestPos = new BlockPos(x, y, z);
        final int reqType = cmp.func_74762_e("requestType");
        switch (reqType) {
            case 2: {
                this.request = cmp.func_74779_i("requestContents");
                break;
            }
            case 1: {
                final NBTTagCompound cmp2 = cmp.func_74775_l("requestStack");
                this.request = new ItemStack(cmp2);
                break;
            }
        }
        this.requestCount = cmp.func_74762_e("requestCount");
    }
}
