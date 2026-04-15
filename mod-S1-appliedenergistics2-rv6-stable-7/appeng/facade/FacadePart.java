// 
// Decompiled by Procyon v0.6.0
// 

package appeng.facade;

import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import appeng.api.AEApi;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.util.AEPartLocation;
import net.minecraft.item.ItemStack;
import appeng.api.parts.IBoxProvider;
import appeng.api.parts.IFacadePart;

public class FacadePart implements IFacadePart, IBoxProvider
{
    private final ItemStack facade;
    private final AEPartLocation side;
    
    public FacadePart(final ItemStack facade, final AEPartLocation side) {
        if (facade == null) {
            throw new IllegalArgumentException("Facade Part constructed on null item.");
        }
        (this.facade = facade.func_77946_l()).func_190920_e(1);
        this.side = side;
    }
    
    public static boolean isFacade(final ItemStack is) {
        return is.func_77973_b() instanceof IFacadeItem;
    }
    
    @Override
    public ItemStack getItemStack() {
        return this.facade;
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper ch, final Entity e) {
        if (e instanceof EntityLivingBase) {
            ch.addBox(0.0, 0.0, 14.0, 16.0, 16.0, 16.0);
        }
        else {
            ch.addBox(0.0, 0.0, 14.0, 16.0, 16.0, 15.9);
        }
    }
    
    @Override
    public AEPartLocation getSide() {
        return this.side;
    }
    
    @Override
    public Item getItem() {
        final ItemStack is = this.getTextureItem();
        if (is.func_190926_b()) {
            return Items.field_190931_a;
        }
        return is.func_77973_b();
    }
    
    @Override
    public int getItemDamage() {
        final ItemStack is = this.getTextureItem();
        if (is.func_190926_b()) {
            return 0;
        }
        return is.func_77952_i();
    }
    
    @Override
    public boolean notAEFacade() {
        return !(this.facade.func_77973_b() instanceof IFacadeItem);
    }
    
    @Override
    public boolean isTransparent() {
        return AEApi.instance().partHelper().getCableRenderMode().transparentFacades || this.getBlockState().func_185914_p();
    }
    
    @Override
    public ItemStack getTextureItem() {
        final Item maybeFacade = this.facade.func_77973_b();
        if (maybeFacade instanceof IFacadeItem) {
            final IFacadeItem facade = (IFacadeItem)maybeFacade;
            return facade.getTextureItem(this.facade);
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public IBlockState getBlockState() {
        final Item maybeFacade = this.facade.func_77973_b();
        if (maybeFacade instanceof IFacadeItem) {
            final IFacadeItem facade = (IFacadeItem)maybeFacade;
            return facade.getTextureBlockState(this.facade);
        }
        return Blocks.field_150359_w.func_176223_P();
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        this.getBoxes(bch, null);
    }
}
