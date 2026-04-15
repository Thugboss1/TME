// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import net.minecraft.nbt.NBTBase;
import blusunrize.immersiveengineering.api.energy.DieselHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import blusunrize.immersiveengineering.common.util.IEItemFluidHandler;
import blusunrize.immersiveengineering.common.util.inventory.IEItemStackHandler;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.capabilities.Capability;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import net.minecraft.tileentity.TileEntity;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.block.Block;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import org.apache.commons.lang3.tuple.Triple;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.shader.ShaderCase;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.fml.common.FMLCommonHandler;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.common.model.TRSRTransformation;
import java.util.Optional;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.api.tool.IDrillHead;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.gui.IESlot;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import java.util.HashMap;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.api.tool.ITool;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;

public class ItemDrill extends ItemUpgradeableTool implements IEItemInterfaces.IAdvancedFluidItem, IOBJModelCallback<ItemStack>, ITool
{
    public static Material[] validMaterials;
    public static HashMap<String, Integer> animationTimer;
    private static final String[][] ROTATING;
    private static final String[][] FIXED;
    private static final Matrix4 matAugers;
    
    public ItemDrill() {
        super("drill", 1, "DRILL", new String[] { "diesel" });
    }
    
    @Override
    public int getSlotCount(final ItemStack stack) {
        return 5;
    }
    
    @Override
    public Slot[] getWorkbenchSlots(final Container container, final ItemStack stack) {
        final IItemHandler inv = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        return new Slot[] { (Slot)new IESlot.DrillHead(inv, 0, 98, 22), (Slot)new IESlot.Upgrades(container, inv, 1, 78, 52, "DRILL", stack, true), (Slot)new IESlot.Upgrades(container, inv, 2, 98, 52, "DRILL", stack, true), (Slot)new IESlot.Upgrades(container, inv, 3, 118, 52, "DRILL", stack, true) };
    }
    
    @Override
    public boolean canModify(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void recalculateUpgrades(final ItemStack stack) {
        super.recalculateUpgrades(stack);
        final FluidStack fs = this.getFluid(stack);
        if (fs != null && fs.amount > this.getCapacity(stack, 2000)) {
            fs.amount = this.getCapacity(stack, 2000);
            ItemNBTHelper.setFluidStack(stack, "Fluid", fs);
        }
    }
    
    @Override
    public void finishUpgradeRecalculation(final ItemStack stack) {
        final FluidStack fs = this.getFluid(stack);
        if (fs != null && fs.amount > this.getCapacity(stack, 2000)) {
            fs.amount = this.getCapacity(stack, 2000);
            ItemNBTHelper.setFluidStack(stack, "Fluid", fs);
        }
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        final FluidStack fs = this.getFluid(stack);
        if (fs != null) {
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.drill.fuel", new Object[0]) + " " + fs.amount + "/" + this.getCapacity(stack, 2000) + "mB");
        }
        else {
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.drill.empty", new Object[0]));
        }
        if (this.getHead(stack).func_190926_b()) {
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.drill.noHead", new Object[0]));
        }
        else {
            final int maxDmg = this.getMaxHeadDamage(stack);
            final int dmg = maxDmg - this.getHeadDamage(stack);
            final float quote = dmg / (float)maxDmg;
            final String status = "" + ((quote < 0.1) ? TextFormatting.RED : ((quote < 0.3) ? TextFormatting.GOLD : ((quote < 0.6) ? TextFormatting.YELLOW : TextFormatting.GREEN)));
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.drill.headDamage", new Object[0]) + " " + status + dmg + "/" + maxDmg);
        }
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public boolean onEntitySwing(final EntityLivingBase entityLiving, final ItemStack stack) {
        if (this.canDrillBeUsed(stack, entityLiving)) {
            if (!ItemDrill.animationTimer.containsKey(entityLiving.func_70005_c_())) {
                ItemDrill.animationTimer.put(entityLiving.func_70005_c_(), 40);
            }
            else if (ItemDrill.animationTimer.get(entityLiving.func_70005_c_()) < 20) {
                ItemDrill.animationTimer.put(entityLiving.func_70005_c_(), 20);
            }
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getTextureReplacement(final ItemStack stack, final String material) {
        if (material.equals("head") && !this.getHead(stack).func_190926_b() && this.getHead(stack).func_77973_b() instanceof IDrillHead) {
            final TextureAtlasSprite spr = ((IDrillHead)this.getHead(stack).func_77973_b()).getDrillTexture(stack, this.getHead(stack));
            return spr;
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldRenderGroup(final ItemStack stack, final String group) {
        if (group.equals("drill_frame") || group.equals("drill_grip")) {
            return true;
        }
        final NBTTagCompound upgrades = this.getUpgrades(stack);
        if (group.equals("upgrade_waterproof")) {
            return upgrades.func_74767_n("waterproof");
        }
        if (group.equals("upgrade_speed")) {
            return upgrades.func_74767_n("oiled");
        }
        if (!this.getHead(stack).func_190926_b()) {
            if (group.equals("drill_head")) {
                return true;
            }
            if (group.equals("upgrade_damage0")) {
                return upgrades.func_74762_e("damage") > 0;
            }
            if (group.equals("upgrade_damage1") || group.equals("upgrade_damage2")) {
                return upgrades.func_74762_e("damage") > 1;
            }
            if (group.equals("upgrade_damage3") || group.equals("upgrade_damage4")) {
                return upgrades.func_74762_e("damage") > 2;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Optional<TRSRTransformation> applyTransformations(final ItemStack stack, final String group, final Optional<TRSRTransformation> transform) {
        if (transform.isPresent()) {
            final NBTTagCompound upgrades = this.getUpgrades(stack);
            if (group.equals("drill_head") && upgrades.func_74762_e("damage") <= 0) {
                final Matrix4 mat = new Matrix4(transform.get().getMatrix());
                mat.translate(-0.25, 0.0, 0.0);
                return Optional.of(new TRSRTransformation(mat.toMatrix4f()));
            }
        }
        return transform;
    }
    
    private boolean shouldRotate(final EntityLivingBase entity, final ItemStack stack, final ItemCameraTransforms.TransformType transform) {
        return entity != null && this.canDrillBeUsed(stack, entity) && (entity.func_184586_b(EnumHand.MAIN_HAND) == stack || entity.func_184586_b(EnumHand.OFF_HAND) == stack) && (transform == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND || transform == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND || transform == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND || transform == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String[][] getSpecialGroups(final ItemStack stack, final ItemCameraTransforms.TransformType transform, final EntityLivingBase entity) {
        if (this.shouldRotate(entity, stack, transform)) {
            return ItemDrill.ROTATING;
        }
        return ItemDrill.FIXED;
    }
    
    @Nonnull
    @Override
    public Matrix4 getTransformForGroups(final ItemStack stack, final String[] groups, final ItemCameraTransforms.TransformType transform, final EntityLivingBase entity, final Matrix4 mat, final float partialTicks) {
        mat.setIdentity();
        if (groups == ItemDrill.FIXED[0]) {
            return ItemDrill.matAugers;
        }
        final float angle = (entity.field_70173_aa % 60 + partialTicks) / 60.0f * 6.2831855f;
        if ("drill_head".equals(groups[0])) {
            mat.rotate(angle, 1.0, 0.0, 0.0);
        }
        else if ("upgrade_damage1".equals(groups[0])) {
            mat.translate(0.4410000145435333, 0.0, 0.0).rotate(angle, 0.0, 1.0, 0.0);
        }
        else if ("upgrade_damage3".equals(groups[0])) {
            mat.translate(0.4410000145435333, 0.0, 0.0).rotate(angle, 0.0, 0.0, 1.0);
        }
        return mat;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return this.getHeadDamage(stack) / (double)this.getMaxHeadDamage(stack);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return this.getHeadDamage(stack) > 0;
    }
    
    public EnumAction func_77661_b(final ItemStack p_77661_1_) {
        return EnumAction.BOW;
    }
    
    @Override
    public void removeFromWorkbench(final EntityPlayer player, final ItemStack stack) {
        final IItemHandler inv = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        if (inv != null && !inv.getStackInSlot(0).func_190926_b() && !inv.getStackInSlot(1).func_190926_b() && !inv.getStackInSlot(2).func_190926_b() && !inv.getStackInSlot(3).func_190926_b()) {
            Utils.unlockIEAdvancement(player, "main/upgrade_drill");
        }
    }
    
    public ItemStack getHead(final ItemStack drill) {
        boolean remote = FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT;
        final IItemHandler cap = (IItemHandler)drill.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        if (!remote && cap.getStackInSlot(0).func_190926_b()) {
            remote = true;
        }
        else if (remote && !ItemNBTHelper.hasKey(drill, "head")) {
            remote = false;
        }
        ItemStack head;
        if (remote) {
            head = new ItemStack(ItemNBTHelper.getTagCompound(drill, "head"));
        }
        else {
            head = cap.getStackInSlot(0);
        }
        return (!head.func_190926_b() && head.func_77973_b() instanceof IDrillHead) ? head : ItemStack.field_190927_a;
    }
    
    public void setHead(final ItemStack drill, final ItemStack head) {
        final IItemHandler inv = (IItemHandler)drill.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        ((IItemHandlerModifiable)inv).setStackInSlot(0, head);
    }
    
    @Override
    public boolean isTool(final ItemStack item) {
        return true;
    }
    
    public boolean canDrillBeUsed(final ItemStack drill, final EntityLivingBase player) {
        return (drill.func_77952_i() != 0 || !player.func_70055_a(Material.field_151586_h) || this.getUpgrades(drill).func_74767_n("waterproof")) && (drill.func_77952_i() != 0 || this.getFluid(drill) != null);
    }
    
    public int getMaxHeadDamage(final ItemStack stack) {
        final ItemStack head = this.getHead(stack);
        return head.func_190926_b() ? 0 : ((IDrillHead)head.func_77973_b()).getMaximumHeadDamage(head);
    }
    
    public int getHeadDamage(final ItemStack stack) {
        final ItemStack head = this.getHead(stack);
        return head.func_190926_b() ? 0 : ((IDrillHead)head.func_77973_b()).getHeadDamage(head);
    }
    
    public boolean isDrillBroken(final ItemStack stack) {
        return this.getHeadDamage(stack) >= this.getMaxHeadDamage(stack) || this.getFluid(stack) == null || this.getFluid(stack).amount < 1;
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase player) {
        return true;
    }
    
    public boolean func_179218_a(final ItemStack stack, final World world, final IBlockState state, final BlockPos pos, final EntityLivingBase living) {
        if (state.func_185887_b(world, pos) != 0.0) {
            final int dmg = ForgeHooks.isToolEffective((IBlockAccess)world, pos, stack) ? 1 : 3;
            final ItemStack head = this.getHead(stack);
            if (!head.func_190926_b()) {
                if (living instanceof EntityPlayer) {
                    if (((EntityPlayer)living).field_71075_bZ.field_75098_d) {
                        return true;
                    }
                    ((IDrillHead)head.func_77973_b()).afterBlockbreak(stack, head, (EntityPlayer)living);
                }
                if (!this.getUpgrades(stack).func_74767_n("oiled") || Utils.RAND.nextInt(4) == 0) {
                    ((IDrillHead)head.func_77973_b()).damageHead(head, dmg);
                }
                this.setHead(stack, head);
                final IFluidHandler handler = (IFluidHandler)FluidUtil.getFluidHandler(stack);
                handler.drain(1, true);
                final Triple<ItemStack, ShaderRegistry.ShaderRegistryEntry, ShaderCase> shader = ShaderRegistry.getStoredShaderAndCase(stack);
                if (shader != null) {
                    ((ShaderRegistry.ShaderRegistryEntry)shader.getMiddle()).getEffectFunction().execute(world, (ItemStack)shader.getLeft(), stack, ((ShaderCase)shader.getRight()).getShaderType(), new Vec3d(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5), null, 0.375f);
                }
            }
        }
        return true;
    }
    
    public int func_77619_b() {
        return 0;
    }
    
    public Multimap getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap multimap = super.getAttributeModifiers(slot, stack);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            final ItemStack head = this.getHead(stack);
            if (!head.func_190926_b()) {
                multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemDrill.field_111210_e, "Tool modifier", (double)(((IDrillHead)head.func_77973_b()).getAttackDamage(head) + this.getUpgrades(stack).func_74762_e("damage")), 0));
                multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemDrill.field_185050_h, "Tool modifier", -2.5, 0));
            }
        }
        return multimap;
    }
    
    public int getHarvestLevel(final ItemStack stack, final String toolClass, @Nullable final EntityPlayer player, @Nullable final IBlockState blockState) {
        final ItemStack head = this.getHead(stack);
        if (!head.func_190926_b()) {
            return ((IDrillHead)head.func_77973_b()).getMiningLevel(head) + ItemNBTHelper.getInt(stack, "harvestLevel");
        }
        return 0;
    }
    
    public Set<String> getToolClasses(final ItemStack stack) {
        if (!this.getHead(stack).func_190926_b() && !this.isDrillBroken(stack)) {
            return (Set<String>)ImmutableSet.of((Object)"pickaxe", (Object)"shovel");
        }
        return super.getToolClasses(stack);
    }
    
    public boolean isEffective(final Material mat) {
        for (final Material m : ItemDrill.validMaterials) {
            if (m == mat) {
                return true;
            }
        }
        return false;
    }
    
    public boolean canHarvestBlock(final IBlockState state, final ItemStack stack) {
        return this.isEffective(state.func_185904_a()) && !this.isDrillBroken(stack);
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        final ItemStack head = this.getHead(stack);
        if (!head.func_190926_b() && !this.isDrillBroken(stack)) {
            return ((IDrillHead)head.func_77973_b()).getMiningSpeed(head) + this.getUpgrades(stack).func_74760_g("speed");
        }
        return super.func_150893_a(stack, state);
    }
    
    public boolean canBreakExtraBlock(final World world, final Block block, final BlockPos pos, final IBlockState state, final EntityPlayer player, final ItemStack drill, final ItemStack head, final boolean inWorld) {
        return block.canHarvestBlock((IBlockAccess)world, pos, player) && this.isEffective(state.func_185904_a()) && !this.isDrillBroken(drill) && (!inWorld || !((IDrillHead)head.func_77973_b()).beforeBlockbreak(drill, head, player));
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos iPos, final EntityPlayer player) {
        final World world = player.field_70170_p;
        if (player.func_70093_af() || world.field_72995_K || !(player instanceof EntityPlayerMP)) {
            return false;
        }
        final RayTraceResult mop = this.func_77621_a(world, player, true);
        final ItemStack head = this.getHead(stack);
        if (mop == null || head.func_190926_b() || this.isDrillBroken(stack)) {
            return false;
        }
        final ImmutableList<BlockPos> additional = ((IDrillHead)head.func_77973_b()).getExtraBlocksDug(head, world, player, mop);
        for (final BlockPos pos : additional) {
            if (!world.func_175667_e(pos)) {
                continue;
            }
            final IBlockState state = world.func_180495_p(pos);
            final Block block = state.func_177230_c();
            if (block == null || block.isAir(state, (IBlockAccess)world, pos) || state.func_185903_a(player, world, pos) == 0.0f) {
                continue;
            }
            if (!this.canBreakExtraBlock(world, block, pos, state, player, stack, head, true)) {
                continue;
            }
            final int xpDropEvent = ForgeHooks.onBlockBreakEvent(world, ((EntityPlayerMP)player).field_71134_c.func_73081_b(), (EntityPlayerMP)player, pos);
            if (xpDropEvent < 0) {
                continue;
            }
            if (player.field_71075_bZ.field_75098_d) {
                block.func_176208_a(world, pos, state, player);
                if (block.removedByPlayer(state, world, pos, player, false)) {
                    block.func_176206_d(world, pos, state);
                }
            }
            else {
                block.func_176208_a(world, pos, state, player);
                final TileEntity te = world.func_175625_s(pos);
                stack.func_179548_a(world, state, pos, player);
                if (block.removedByPlayer(state, world, pos, player, true)) {
                    block.func_176206_d(world, pos, state);
                    block.func_180657_a(world, player, pos, state, te, stack);
                    block.func_180637_b(world, pos, xpDropEvent);
                }
            }
            world.func_175718_b(2001, pos, Block.func_176210_f(state));
            ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketBlockChange(world, pos));
        }
        return false;
    }
    
    @Override
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        if (slotChanged) {
            return true;
        }
        if (oldStack.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null) && newStack.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
            final CapabilityShader.ShaderWrapper wrapperOld = (CapabilityShader.ShaderWrapper)oldStack.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            final CapabilityShader.ShaderWrapper wrapperNew = (CapabilityShader.ShaderWrapper)newStack.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            if (!ItemStack.func_77989_b(wrapperOld.getShaderItem(), wrapperNew.getShaderItem())) {
                return true;
            }
        }
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged);
    }
    
    @Override
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        if (!stack.func_190926_b()) {
            return (ICapabilityProvider)new IEItemStackHandler(stack) {
                IEItemFluidHandler fluids = new IEItemFluidHandler(stack, 2000);
                CapabilityShader.ShaderWrapper_Item shaders = new CapabilityShader.ShaderWrapper_Item("immersiveengineering:drill", stack);
                
                @Override
                public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
                    return capability == CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY || capability == CapabilityShader.SHADER_CAPABILITY || super.hasCapability(capability, facing);
                }
                
                @Override
                public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
                    if (capability == CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY) {
                        return (T)this.fluids;
                    }
                    if (capability == CapabilityShader.SHADER_CAPABILITY) {
                        return (T)this.shaders;
                    }
                    return super.getCapability(capability, facing);
                }
            };
        }
        return null;
    }
    
    @Override
    public int getCapacity(final ItemStack container, final int baseCapacity) {
        return baseCapacity + this.getUpgrades(container).func_74762_e("capacity");
    }
    
    @Override
    public boolean allowFluid(final ItemStack container, final FluidStack fluid) {
        return fluid != null && DieselHandler.isValidDrillFuel(fluid.getFluid());
    }
    
    @Nullable
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        NBTTagCompound ret = super.getNBTShareTag(stack);
        if (ret == null) {
            ret = new NBTTagCompound();
        }
        else {
            ret = ret.func_74737_b();
        }
        final NBTTagCompound tmp = new NBTTagCompound();
        this.getHead(stack).func_77955_b(tmp);
        ret.func_74782_a("head", (NBTBase)tmp);
        return ret;
    }
    
    static {
        ItemDrill.validMaterials = new Material[] { Material.field_151574_g, Material.field_151571_B, Material.field_151592_s, Material.field_151577_b, Material.field_151578_c, Material.field_151588_w, Material.field_151573_f, Material.field_151598_x, Material.field_76233_E, Material.field_151576_e, Material.field_151595_p, Material.field_151597_y };
        ItemDrill.animationTimer = new HashMap<String, Integer>();
        ROTATING = new String[][] { { "drill_head", "upgrade_damage0" }, { "upgrade_damage1", "upgrade_damage2" }, { "upgrade_damage3", "upgrade_damage4" } };
        FIXED = new String[][] { { "upgrade_damage1", "upgrade_damage2", "upgrade_damage3", "upgrade_damage4" } };
        matAugers = new Matrix4().translate(0.4410000145435333, 0.0, 0.0);
    }
}
