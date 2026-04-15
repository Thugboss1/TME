// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import hellfirepvp.modularmachinery.common.machine.IOType;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import hellfirepvp.modularmachinery.common.lib.RequirementTypesMM;
import javax.annotation.Nonnull;
import com.google.common.collect.Iterables;
import hellfirepvp.modularmachinery.common.crafting.helper.RecipeCraftingContext;
import hellfirepvp.modularmachinery.common.tiles.TileMachineController;
import net.minecraft.nbt.NBTTagList;
import java.util.HashMap;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class ActiveMachineRecipe
{
    private final MachineRecipe recipe;
    private Map<ResourceLocation, NBTTagCompound> dataMap;
    private int tick;
    
    public ActiveMachineRecipe(final MachineRecipe recipe) {
        this.dataMap = new HashMap<ResourceLocation, NBTTagCompound>();
        this.tick = 0;
        this.recipe = recipe;
    }
    
    public ActiveMachineRecipe(final NBTTagCompound serialized) {
        this.dataMap = new HashMap<ResourceLocation, NBTTagCompound>();
        this.tick = 0;
        this.recipe = RecipeRegistry.getRegistry().getRecipe(new ResourceLocation(serialized.func_74779_i("recipeName")));
        this.tick = serialized.func_74762_e("tick");
        if (serialized.func_150297_b("data", 9)) {
            final NBTTagList listData = serialized.func_150295_c("data", 10);
            for (int i = 0; i < listData.func_74745_c(); ++i) {
                final NBTTagCompound tag = listData.func_150305_b(i);
                final String key = tag.func_74779_i("key");
                final NBTTagCompound data = tag.func_74775_l("data");
                if (!key.isEmpty()) {
                    this.dataMap.put(new ResourceLocation(key), data);
                }
            }
        }
    }
    
    public void reset() {
        this.tick = 0;
    }
    
    public MachineRecipe getRecipe() {
        return this.recipe;
    }
    
    @Nonnull
    public TileMachineController.CraftingStatus tick(final TileMachineController ctrl, final RecipeCraftingContext context) {
        if (this.isCompleted(ctrl, context)) {
            return TileMachineController.CraftingStatus.working();
        }
        final RecipeCraftingContext.CraftingCheckResult check;
        if (!(check = context.ioTick(this.tick)).isFailure()) {
            ++this.tick;
            return TileMachineController.CraftingStatus.working();
        }
        this.tick = 0;
        return TileMachineController.CraftingStatus.failure((String)Iterables.getFirst((Iterable)check.getUnlocalizedErrorMessages(), (Object)""));
    }
    
    public int getTick() {
        return this.tick;
    }
    
    @Nonnull
    public Map<ResourceLocation, NBTTagCompound> getData() {
        return this.dataMap;
    }
    
    @Nonnull
    public NBTTagCompound getOrCreateData(final ResourceLocation key) {
        return this.dataMap.computeIfAbsent(key, k -> new NBTTagCompound());
    }
    
    public boolean isCompleted(final TileMachineController controller, final RecipeCraftingContext context) {
        int time = this.recipe.getRecipeTotalTickTime();
        time = Math.round(RecipeModifier.applyModifiers(context.getModifiers(RequirementTypesMM.REQUIREMENT_DURATION), RequirementTypesMM.REQUIREMENT_DURATION, null, (float)time, false));
        return this.tick >= time;
    }
    
    public void start(final RecipeCraftingContext context) {
        context.startCrafting();
    }
    
    public void complete(final RecipeCraftingContext completionContext) {
        completionContext.finishCrafting();
    }
    
    public NBTTagCompound serialize() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("tick", this.tick);
        tag.func_74778_a("recipeName", this.recipe.getRegistryName().toString());
        final NBTTagList listData = new NBTTagList();
        for (final Map.Entry<ResourceLocation, NBTTagCompound> dataEntry : this.dataMap.entrySet()) {
            final NBTTagCompound tagData = new NBTTagCompound();
            tagData.func_74778_a("key", dataEntry.getKey().toString());
            tagData.func_74782_a("data", (NBTBase)dataEntry.getValue());
        }
        tag.func_74782_a("data", (NBTBase)listData);
        return tag;
    }
}
