// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.overlay;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Collection;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraftforge.common.IShearable;
import mcp.mobius.waila.utils.ModIdentification;
import mcp.mobius.waila.api.IWailaDataAccessor;
import mcp.mobius.waila.api.IWailaDataProvider;
import net.minecraft.init.Blocks;
import java.util.Iterator;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaEntityAccessor;
import mcp.mobius.waila.api.impl.DataAccessorCommon;
import mcp.mobius.waila.api.IWailaEntityProvider;
import java.util.List;
import mcp.mobius.waila.api.impl.ModuleRegistrar;
import java.util.ArrayList;
import net.minecraft.util.math.Vec3d;
import mcp.mobius.waila.api.impl.ConfigHandler;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;

public class RayTracing
{
    private static RayTracing _instance;
    private RayTraceResult target;
    private ItemStack targetStack;
    private Minecraft mc;
    
    private RayTracing() {
        this.target = null;
        this.targetStack = ItemStack.field_190927_a;
        this.mc = Minecraft.func_71410_x();
    }
    
    public void fire() {
        if (this.mc.field_71476_x != null && this.mc.field_71476_x.field_72313_a == RayTraceResult.Type.ENTITY) {
            this.target = this.mc.field_71476_x;
            this.targetStack = ItemStack.field_190927_a;
            return;
        }
        final Entity viewpoint = this.mc.func_175606_aa();
        if (viewpoint == null) {
            return;
        }
        this.target = this.rayTrace(viewpoint, this.mc.field_71442_b.func_78757_d(), 0.0f);
    }
    
    public RayTraceResult getTarget() {
        return this.target;
    }
    
    public ItemStack getTargetStack() {
        return this.targetStack = ((this.target != null && this.target.field_72313_a == RayTraceResult.Type.BLOCK) ? this.getIdentifierStack() : ItemStack.field_190927_a);
    }
    
    public Entity getTargetEntity() {
        return (this.target.field_72313_a == RayTraceResult.Type.ENTITY) ? this.getIdentifierEntity() : null;
    }
    
    public RayTraceResult rayTrace(final Entity entity, final double playerReach, final float partialTicks) {
        final Vec3d eyePosition = entity.func_174824_e(partialTicks);
        final Vec3d lookVector = entity.func_70676_i(partialTicks);
        final Vec3d traceEnd = eyePosition.func_72441_c(lookVector.field_72450_a * playerReach, lookVector.field_72448_b * playerReach, lookVector.field_72449_c * playerReach);
        return entity.func_130014_f_().func_72901_a(eyePosition, traceEnd, ConfigHandler.instance().getConfig("general", "waila.cfg.liquid", true));
    }
    
    public ItemStack getIdentifierStack() {
        final ArrayList<ItemStack> items = this.getIdentifierItems();
        if (items.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        items.sort((stack0, stack1) -> stack1.func_77952_i() - stack0.func_77952_i());
        return items.get(0);
    }
    
    public Entity getIdentifierEntity() {
        if (this.target == null) {
            return null;
        }
        final ArrayList<Entity> ents = new ArrayList<Entity>();
        if (ModuleRegistrar.instance().hasOverrideEntityProviders(this.target.field_72308_g)) {
            for (final List<IWailaEntityProvider> listProviders : ModuleRegistrar.instance().getOverrideEntityProviders(this.target.field_72308_g).values()) {
                for (final IWailaEntityProvider provider : listProviders) {
                    ents.add(provider.getWailaOverride(DataAccessorCommon.instance, ConfigHandler.instance()));
                }
            }
        }
        return (ents.size() > 0) ? ents.get(0) : this.target.field_72308_g;
    }
    
    public ArrayList<ItemStack> getIdentifierItems() {
        final ArrayList<ItemStack> items = new ArrayList<ItemStack>();
        if (this.target == null) {
            return items;
        }
        final EntityPlayer player = (EntityPlayer)this.mc.field_71439_g;
        final World world = (World)this.mc.field_71441_e;
        final BlockPos pos = this.target.func_178782_a();
        final Block mouseoverBlock = world.func_180495_p(pos).func_177230_c();
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (mouseoverBlock == Blocks.field_150350_a) {
            return items;
        }
        if (ModuleRegistrar.instance().hasStackProviders(mouseoverBlock)) {
            for (final List<IWailaDataProvider> providersList : ModuleRegistrar.instance().getStackProviders(mouseoverBlock).values()) {
                for (final IWailaDataProvider provider : providersList) {
                    final ItemStack providerStack = provider.getWailaStack(DataAccessorCommon.instance, ConfigHandler.instance());
                    if (providerStack.func_190926_b()) {
                        continue;
                    }
                    items.add(providerStack);
                }
            }
        }
        if (tileEntity != null && ModuleRegistrar.instance().hasStackProviders(tileEntity)) {
            for (final List<IWailaDataProvider> providersList : ModuleRegistrar.instance().getStackProviders(tileEntity).values()) {
                for (final IWailaDataProvider provider : providersList) {
                    final ItemStack providerStack = provider.getWailaStack(DataAccessorCommon.instance, ConfigHandler.instance());
                    if (providerStack.func_190926_b()) {
                        continue;
                    }
                    items.add(providerStack);
                }
            }
        }
        if (!items.isEmpty()) {
            return items;
        }
        final ItemStack pick = mouseoverBlock.getPickBlock(world.func_180495_p(pos), this.target, world, pos, player);
        if (pick == null) {
            throw new NullPointerException(mouseoverBlock.getRegistryName() + " from mod " + ModIdentification.findModContainer(mouseoverBlock.getRegistryName().func_110624_b()).getName() + " returned a null ItemStack in getPickBlock(...). Please report this to them.");
        }
        if (!pick.func_190926_b()) {
            items.add(pick);
        }
        if (!items.isEmpty()) {
            return items;
        }
        if (mouseoverBlock instanceof IShearable) {
            final IShearable shearable = (IShearable)mouseoverBlock;
            if (shearable.isShearable(new ItemStack((Item)Items.field_151097_aZ), (IBlockAccess)world, pos)) {
                items.addAll(shearable.onSheared(new ItemStack((Item)Items.field_151097_aZ), (IBlockAccess)world, pos, 0));
            }
        }
        if (items.isEmpty() && Item.func_150898_a(mouseoverBlock) != Item.func_150898_a(Blocks.field_150350_a)) {
            if (Item.func_150898_a(mouseoverBlock).func_77614_k()) {
                items.add(new ItemStack(mouseoverBlock, 1, mouseoverBlock.func_176201_c(world.func_180495_p(pos))));
            }
            else {
                items.add(new ItemStack(mouseoverBlock));
            }
        }
        return items;
    }
    
    public static RayTracing instance() {
        if (RayTracing._instance == null) {
            RayTracing._instance = new RayTracing();
        }
        return RayTracing._instance;
    }
    
    public static RayTraceResult rayTraceServer(final Entity entity, final double distance) {
        final double eyeHeight = entity.field_70163_u + entity.func_70047_e();
        final Vec3d headVec = new Vec3d(entity.field_70165_t, eyeHeight, entity.field_70161_v);
        final Vec3d start = new Vec3d(headVec.field_72450_a, headVec.field_72448_b, headVec.field_72449_c);
        final Vec3d lookVec = entity.func_70676_i(1.0f);
        headVec.func_178787_e(new Vec3d(lookVec.field_72450_a * distance, lookVec.field_72448_b * distance, lookVec.field_72449_c * distance));
        return entity.func_130014_f_().func_72901_a(start, headVec, ConfigHandler.instance().getConfig("general", "waila.cfg.liquid", true));
    }
}
