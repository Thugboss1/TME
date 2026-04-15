// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import com.rwtema.extrautils2.utils.datastructures.ThreadLocalBoolean;
import com.google.common.collect.Sets;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import com.rwtema.extrautils2.compatibility.BlockCompat;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import java.util.Iterator;
import com.google.common.base.Throwables;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.IShearable;
import net.minecraftforge.common.IPlantable;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraftforge.common.MinecraftForge;
import com.rwtema.extrautils2.ExtraUtils2;
import java.util.Locale;
import com.rwtema.extrautils2.backend.XUItem;
import com.rwtema.extrautils2.utils.helpers.CollectionHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.HashMap;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.Set;
import com.rwtema.extrautils2.backend.IXUItem;
import net.minecraft.item.ItemTool;

public class ItemSickle extends ItemTool implements IXUItem
{
    public static final String[] TYPE_NAMES;
    private static final Set<Block> EFFECTIVE_ON;
    public static Item.ToolMaterial[] VANILLA_MATERIALS;
    static ThreadLocal<Boolean> calling;
    private final String name;
    public HashMap<String, Integer> toolRanges;
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite sprite;
    
    public ItemSickle(final int i) {
        super(3.0f, -3.0f, ItemSickle.VANILLA_MATERIALS[i], (Set)ItemSickle.EFFECTIVE_ON);
        this.toolRanges = CollectionHelper.populateMap(new HashMap<String, Integer>(), Item.ToolMaterial.WOOD.toString(), 1, Item.ToolMaterial.STONE.toString(), 2, Item.ToolMaterial.IRON.toString(), 3, Item.ToolMaterial.GOLD.toString(), 1, Item.ToolMaterial.DIAMOND.toString(), 4);
        this.name = ItemSickle.TYPE_NAMES[i];
        XUItem.items.add(this);
        this.func_77655_b("extrautils2:" + this.name.toLowerCase(Locale.ENGLISH));
        this.func_77637_a(ExtraUtils2.creativeTabExtraUtils);
        this.func_77656_e(this.field_77862_b.func_77997_a() * 9);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerTextures() {
        Textures.register("tools/" + this.name);
    }
    
    @SideOnly(Side.CLIENT)
    public IBakedModel createModel(final int metadata) {
        return (IBakedModel)new PassthruModelItem(this);
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getBaseTexture() {
        return this.sprite;
    }
    
    @SideOnly(Side.CLIENT)
    public void addQuads(final PassthruModelItem.ModelLayer model, final ItemStack stack, final World world, final EntityLivingBase entity) {
        model.addSprite(this.sprite);
    }
    
    @SideOnly(Side.CLIENT)
    public void postTextureRegister() {
        this.sprite = (TextureAtlasSprite)Textures.sprites.get((Object)("tools/" + this.name));
    }
    
    @SideOnly(Side.CLIENT)
    public boolean renderAsTool() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void clearCaches() {
        this.sprite = null;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean allowOverride() {
        return true;
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack stack) {
        return Lang.translate(this.func_77657_g(stack) + ".name", StringHelper.sepWords(((ResourceLocation)Item.field_150901_e.func_177774_c((Object)this)).func_110623_a().replace("Item", "")));
    }
    
    public boolean func_150897_b(final IBlockState state) {
        final Block block = state.func_177230_c();
        return block instanceof IPlantable || block instanceof IShearable;
    }
    
    public float func_150893_a(@Nonnull final ItemStack stack, final IBlockState state) {
        return (state.func_177230_c() instanceof IPlantable) ? this.field_77864_a : super.func_150893_a(stack, state);
    }
    
    public boolean onBlockStartBreak(final ItemStack itemstack, final BlockPos pos, final EntityPlayer player) {
        if (ItemSickle.calling.get()) {
            return false;
        }
        final World worldObj = player.field_70170_p;
        final IBlockState blockState1 = worldObj.func_180495_p(pos);
        final Block block = blockState1.func_177230_c();
        if (worldObj.field_72995_K || !this.func_150897_b(blockState1)) {
            return false;
        }
        final String toolMaterial = this.func_77861_e();
        if (!this.toolRanges.containsKey(toolMaterial)) {
            return false;
        }
        final int range = this.toolRanges.get(toolMaterial);
        try {
            ItemSickle.calling.set(true);
            for (final BlockPos.MutableBlockPos blockPos : BlockPos.func_177975_b(pos.func_177982_a(-range, -range, -range), pos.func_177982_a(range, range, range))) {
                final IBlockState blockState2 = worldObj.func_180495_p((BlockPos)blockPos);
                if (block == blockState2.func_177230_c()) {
                    ExtraUtils2.proxy.onBlockStartBreak(worldObj, itemstack, (BlockPos)blockPos, player, true);
                }
            }
            ItemSickle.calling.set(false);
        }
        catch (final Throwable throwable) {
            ItemSickle.calling.set(false);
            throw Throwables.propagate(throwable);
        }
        return true;
    }
    
    public int getMaxMetadata() {
        return 0;
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void rightClickHandler(final PlayerInteractEvent.RightClickBlock event) {
        final ItemStack stack = event.getItemStack();
        if (StackHelper.isNull(stack) || stack.func_77973_b() != this) {
            return;
        }
        if (ItemSickle.calling.get()) {
            return;
        }
        final World world = event.getWorld();
        final BlockPos pos = event.getPos();
        final IBlockState state = world.func_180495_p(pos);
        if (!this.func_150897_b(state)) {
            return;
        }
        event.setCanceled(true);
        event.setUseBlock(Event.Result.DENY);
        event.setUseItem(Event.Result.DENY);
        if (world.field_72995_K) {
            return;
        }
        try {
            ItemSickle.calling.set(true);
            final String toolMaterial = this.func_77861_e();
            if (!this.toolRanges.containsKey(toolMaterial)) {
                return;
            }
            final int range = this.toolRanges.get(toolMaterial);
            final EntityPlayer player = event.getEntityPlayer();
            final EnumFacing side = event.getFace();
            final Vec3d hitVec = event.getHitVec();
            final float hitX = (float)hitVec.field_72450_a;
            final float hitY = (float)hitVec.field_72448_b;
            final float hitZ = (float)hitVec.field_72449_c;
            final EnumHand hand = event.getHand();
            for (final BlockPos.MutableBlockPos blockPos : BlockPos.func_177975_b(pos.func_177982_a(-range, -range, -range), pos.func_177982_a(range, range, range))) {
                final IBlockState blockState = world.func_180495_p((BlockPos)blockPos);
                if (blockState.func_177230_c() == state.func_177230_c()) {
                    final PlayerInteractEvent.RightClickBlock subevent = BlockCompat.onRightClickBlock(player, hand, stack, pos, side, ForgeHooks.rayTraceEyeHitVec((EntityLivingBase)player, 2.0));
                    if (subevent.isCanceled() || subevent.getUseBlock() == Event.Result.DENY) {
                        continue;
                    }
                    CompatHelper.activateBlock(blockState.func_177230_c(), world, pos, blockState, player, hand, stack, side, hitX, hitY, hitZ);
                }
            }
        }
        finally {
            ItemSickle.calling.set(false);
        }
    }
    
    static {
        TYPE_NAMES = new String[] { "sickle_wood", "sickle_stone", "sickle_iron", "sickle_gold", "sickle_diamond" };
        EFFECTIVE_ON = Sets.newHashSet((Object[])new Block[] { (Block)Blocks.field_150329_H, (Block)Blocks.field_150362_t, (Block)Blocks.field_150361_u });
        ItemSickle.VANILLA_MATERIALS = new Item.ToolMaterial[] { Item.ToolMaterial.WOOD, Item.ToolMaterial.STONE, Item.ToolMaterial.IRON, Item.ToolMaterial.GOLD, Item.ToolMaterial.DIAMOND };
        ItemSickle.calling = new ThreadLocalBoolean(false);
    }
}
