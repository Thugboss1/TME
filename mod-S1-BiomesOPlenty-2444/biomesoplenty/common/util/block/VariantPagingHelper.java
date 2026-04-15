// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.util.block;

import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import java.util.Collection;
import java.util.ArrayList;
import java.util.HashMap;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import net.minecraft.block.properties.PropertyEnum;
import java.util.Map;
import biomesoplenty.api.enums.IPagedVariants;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.Block;

public class VariantPagingHelper<B extends Block, V extends Enum<V> & IStringSerializable & IPagedVariants>
{
    protected int variantsPerPage;
    protected Class<V> variantsEnumClass;
    protected Map<Integer, PropertyEnum> pageNumToProperty;
    protected Map<V, PageIndex> variantToPageIndex;
    protected Map<Integer, V> masterIndexToVariant;
    protected Map<Integer, B> pageNumToBlock;
    protected Map<B, Integer> blockToPageNum;
    
    public VariantPagingHelper(final int variantsPerPage, final Class<V> variantsEnumClass) {
        this(variantsPerPage, (Class)variantsEnumClass, Predicates.alwaysTrue());
    }
    
    public VariantPagingHelper(final int variantsPerPage, final Class<V> variantsEnumClass, final Predicate<V> filter) {
        this.pageNumToProperty = new HashMap<Integer, PropertyEnum>();
        this.variantToPageIndex = new HashMap<V, PageIndex>();
        this.masterIndexToVariant = new HashMap<Integer, V>();
        this.pageNumToBlock = new HashMap<Integer, B>();
        this.blockToPageNum = new HashMap<B, Integer>();
        this.variantsPerPage = variantsPerPage;
        this.variantsEnumClass = variantsEnumClass;
        final Object[] variants = variantsEnumClass.getEnumConstants();
        if (variants == null) {
            throw new IllegalArgumentException("Failed creating PagedBlock - variantsEnumClass has no enum constants - is it an enum class?");
        }
        ArrayList<V> currentPage = new ArrayList<V>();
        int currentPageNum = 0;
        final int index = 0;
        for (final Object obj : variants) {
            final V variant = (V)obj;
            if (filter.apply((Object)variant)) {
                currentPage.add(variant);
                if (currentPage.size() == variantsPerPage) {
                    this.addVariantPage(currentPageNum, currentPage);
                    currentPage = new ArrayList<V>();
                    ++currentPageNum;
                }
            }
        }
        if (!currentPage.isEmpty()) {
            this.addVariantPage(currentPageNum, currentPage);
        }
    }
    
    protected void addVariantPage(final int pageNum, final ArrayList<V> variants) {
        for (int index = 0; index < variants.size(); ++index) {
            final V variant = variants.get(index);
            this.variantToPageIndex.put(variant, new PageIndex(pageNum, index));
            this.masterIndexToVariant.put(pageNum * this.variantsPerPage + index, variant);
        }
        this.pageNumToProperty.put(pageNum, PropertyEnum.func_177707_a("variant", (Class)this.variantsEnumClass, (Collection)variants));
    }
    
    public void addBlock(final int pageNum, final B block) {
        this.pageNumToBlock.put(pageNum, block);
        this.blockToPageNum.put(block, pageNum);
    }
    
    public int getVariantsPerPage() {
        return this.variantsPerPage;
    }
    
    public int getNumPages() {
        return this.pageNumToProperty.size();
    }
    
    public PropertyEnum getVariantProperty(final int pageNum) {
        return this.pageNumToProperty.get(pageNum);
    }
    
    public int getIndex(final V variant) {
        return this.variantToPageIndex.get(variant).getIndex();
    }
    
    public int getPageNum(final V variant) {
        return this.variantToPageIndex.get(variant).getPageNum();
    }
    
    public int getPageNum(final B block) {
        return this.blockToPageNum.get(block);
    }
    
    public V getVariant(final int pageNum, final int index) {
        V value = this.masterIndexToVariant.get(pageNum * this.variantsPerPage + index);
        if (value == null) {
            value = (V)this.getBlock(pageNum).func_176223_P().func_177229_b((IProperty)this.getVariantProperty(pageNum));
        }
        return value;
    }
    
    public V getVariant(final B block, final int index) {
        return this.getVariant(this.getPageNum(block), index);
    }
    
    public B getBlock(final int pageNum) {
        return this.pageNumToBlock.get(pageNum);
    }
    
    public B getBlock(final V variant) {
        return this.pageNumToBlock.get(this.getPageNum(variant));
    }
    
    public IBlockState getVariantState(final V variant) {
        return this.getBlock(variant).func_176223_P().func_177226_a((IProperty)this.getVariantProperty(this.getPageNum(variant)), (Comparable)variant);
    }
    
    public ItemStack getVariantItem(final V variant) {
        return this.getVariantItem(variant, 1);
    }
    
    public ItemStack getVariantItem(final V variant, final int howMany) {
        return new ItemStack(this.getBlock(variant), howMany, this.getBlock(variant).func_176201_c(this.getVariantState(variant)));
    }
    
    public class PageIndex
    {
        private int pageNum;
        private int index;
        
        public PageIndex(final int pageNum, final int index) {
            this.pageNum = pageNum;
            this.index = index;
        }
        
        public int getPageNum() {
            return this.pageNum;
        }
        
        public int getIndex() {
            return this.index;
        }
        
        @Override
        public String toString() {
            return "page:" + this.pageNum + " index:" + this.index;
        }
    }
}
