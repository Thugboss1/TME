// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.morphtool;

import java.util.Iterator;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import java.util.HashMap;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import java.util.Locale;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.nbt.NBTBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Consumer;
import net.minecraftforge.event.entity.player.PlayerDestroyItemEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import java.util.Map;

public final class MorphingHandler
{
    public static final MorphingHandler INSTANCE;
    public static final String MINECRAFT = "minecraft";
    public static final String TAG_MORPHING_TOOL = "morphtool:is_morphing";
    public static final String TAG_MORPH_TOOL_DATA = "morphtool:data";
    public static final String TAG_MORPH_TOOL_DISPLAY_NAME = "morphtool:displayName";
    private static final Map<String, String> modNames;
    
    @SubscribeEvent
    public void onItemDropped(final ItemTossEvent event) {
        if (!event.getPlayer().func_70093_af()) {
            return;
        }
        final EntityItem e = event.getEntityItem();
        final ItemStack stack = e.func_92059_d();
        removeItemFromTool((Entity)e, stack, false, copy -> e.func_92058_a(copy));
    }
    
    @SubscribeEvent
    public void onItemBroken(final PlayerDestroyItemEvent event) {
        removeItemFromTool((Entity)event.getEntityPlayer(), event.getOriginal(), true, morph -> event.getEntityPlayer().func_184611_a(event.getHand(), morph));
    }
    
    public static void removeItemFromTool(final Entity e, final ItemStack stack, final boolean itemBroken, final Consumer<ItemStack> consumer) {
        if (!stack.func_190926_b() && isMorphTool(stack) && stack.func_77973_b() != ModItems.tool) {
            final NBTTagCompound morphData = stack.func_77978_p().func_74775_l("morphtool:data").func_74737_b();
            final ItemStack morph = makeMorphedStack(stack, "minecraft", morphData);
            final NBTTagCompound newMorphData = morph.func_77978_p().func_74775_l("morphtool:data");
            newMorphData.func_82580_o(getModFromStack(stack));
            if (!itemBroken) {
                if (!e.func_130014_f_().field_72995_K) {
                    final EntityItem newItem = new EntityItem(e.func_130014_f_(), e.field_70165_t, e.field_70163_u, e.field_70161_v, morph);
                    e.func_130014_f_().func_72838_d((Entity)newItem);
                }
                final ItemStack copy = stack.func_77946_l();
                NBTTagCompound copyCmp = copy.func_77978_p();
                if (copyCmp == null) {
                    copyCmp = new NBTTagCompound();
                    copy.func_77982_d(copyCmp);
                }
                copyCmp.func_82580_o("display");
                final String displayName = copyCmp.func_74779_i("morphtool:displayName");
                if (!displayName.isEmpty() && !displayName.equals(copy.func_82833_r())) {
                    copy.func_151001_c(displayName);
                }
                copyCmp.func_82580_o("morphtool:is_morphing");
                copyCmp.func_82580_o("morphtool:displayName");
                copyCmp.func_82580_o("morphtool:data");
                consumer.accept(copy);
            }
            else {
                consumer.accept(morph);
            }
        }
    }
    
    public static String getModFromState(final IBlockState state) {
        return getModOrAlias(state.func_177230_c().getRegistryName().func_110624_b());
    }
    
    public static String getModFromStack(final ItemStack stack) {
        return getModOrAlias(stack.func_190926_b() ? "minecraft" : stack.func_77973_b().getCreatorModId(stack));
    }
    
    public static String getModOrAlias(final String mod) {
        return ConfigHandler.aliases.containsKey(mod) ? ConfigHandler.aliases.get(mod) : mod;
    }
    
    public static ItemStack getShiftStackForMod(final ItemStack stack, final String mod) {
        if (!stack.func_77942_o()) {
            return stack;
        }
        final String currentMod = getModFromStack(stack);
        if (mod.equals(currentMod)) {
            return stack;
        }
        final NBTTagCompound morphData = stack.func_77978_p().func_74775_l("morphtool:data");
        return makeMorphedStack(stack, mod, morphData);
    }
    
    public static ItemStack makeMorphedStack(final ItemStack currentStack, final String targetMod, final NBTTagCompound morphData) {
        final String currentMod = getModFromStack(currentStack);
        NBTTagCompound currentCmp = new NBTTagCompound();
        currentStack.func_77955_b(currentCmp);
        currentCmp = currentCmp.func_74737_b();
        if (currentCmp.func_74764_b("tag")) {
            currentCmp.func_74775_l("tag").func_82580_o("morphtool:data");
        }
        if (!currentMod.equalsIgnoreCase("minecraft") && !currentMod.equalsIgnoreCase("morphtool")) {
            morphData.func_74782_a(currentMod, (NBTBase)currentCmp);
        }
        ItemStack stack;
        if (targetMod.equals("minecraft")) {
            stack = new ItemStack(ModItems.tool);
        }
        else {
            final NBTTagCompound targetCmp = morphData.func_74775_l(targetMod);
            morphData.func_82580_o(targetMod);
            stack = new ItemStack(targetCmp);
            if (stack.func_190926_b()) {
                stack = new ItemStack(ModItems.tool);
            }
        }
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        final NBTTagCompound stackCmp = stack.func_77978_p();
        stackCmp.func_74782_a("morphtool:data", (NBTBase)morphData);
        stackCmp.func_74757_a("morphtool:is_morphing", true);
        if (stack.func_77973_b() != ModItems.tool) {
            String displayName = stack.func_82833_r();
            if (stackCmp.func_74764_b("morphtool:displayName")) {
                displayName = stackCmp.func_74779_i("morphtool:displayName");
            }
            else {
                stackCmp.func_74778_a("morphtool:displayName", displayName);
            }
            stack.func_151001_c(TextFormatting.RESET + I18n.func_74837_a("morphtool.sudo_name", new Object[] { TextFormatting.GREEN + displayName + TextFormatting.RESET }));
        }
        stack.func_190920_e(1);
        return stack;
    }
    
    public static String getModNameForId(String modId) {
        modId = modId.toLowerCase(Locale.ENGLISH);
        return MorphingHandler.modNames.containsKey(modId) ? MorphingHandler.modNames.get(modId) : modId;
    }
    
    public static boolean isMorphTool(final ItemStack stack) {
        return !stack.func_190926_b() && (stack.func_77973_b() == ModItems.tool || (stack.func_77942_o() && stack.func_77978_p().func_74767_n("morphtool:is_morphing")));
    }
    
    public static RayTraceResult raycast(final Entity e, final double len) {
        Vec3d vec = new Vec3d(e.field_70165_t, e.field_70163_u, e.field_70161_v);
        if (e instanceof EntityPlayer) {
            vec = vec.func_178787_e(new Vec3d(0.0, (double)e.func_70047_e(), 0.0));
        }
        final Vec3d look = e.func_70040_Z();
        if (look == null) {
            return null;
        }
        return raycast(e.func_130014_f_(), vec, look, len);
    }
    
    public static RayTraceResult raycast(final World world, final Vec3d origin, final Vec3d ray, final double len) {
        final Vec3d end = origin.func_178787_e(ray.func_72432_b().func_186678_a(len));
        final RayTraceResult pos = world.func_72933_a(origin, end);
        return pos;
    }
    
    static {
        INSTANCE = new MorphingHandler();
        modNames = new HashMap<String, String>();
        for (final Map.Entry<String, ModContainer> modEntry : Loader.instance().getIndexedModList().entrySet()) {
            MorphingHandler.modNames.put(modEntry.getKey().toLowerCase(Locale.ENGLISH), modEntry.getValue().getName());
        }
    }
}
