package ironfurnaces.inventory;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.Container;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import org.jetbrains.annotations.Nullable;

public final class ContainerItemAccess {

    private ContainerItemAccess() {
    }

    @Nullable
    public static Container find(Level level, BlockPos pos, Direction fromFace) {
        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof Container container) {
            return container;
        }
        Container hopper = HopperBlockEntity.getContainerAt(level, pos);
        return hopper;
    }

    public static ItemStack getStack(Container container, int slot) {
        return container.getItem(slot);
    }

    public static int slotLimit(Container container, int slot, ItemStack aboutToInsert) {
        ItemStack current = container.getItem(slot);
        int itemLimit = aboutToInsert.isEmpty() ? container.getMaxStackSize() : aboutToInsert.getMaxStackSize();
        if (!current.isEmpty()) {
            itemLimit = current.getMaxStackSize();
        }
        return Math.min(container.getMaxStackSize(), itemLimit);
    }

    public static int slotSpace(Container container, int slot, ItemStack aboutToInsert) {
        ItemStack current = getStack(container, slot);
        return Math.max(0, slotLimit(container, slot, aboutToInsert) - current.getCount());
    }

    public static boolean canInsert(Container container, int slot, ItemStack stack, @Nullable Direction face) {
        if (stack.isEmpty()) {
            return true;
        }
        if (!container.canPlaceItem(slot, stack)) {
            return false;
        }
        if (container instanceof WorldlyContainer worldly && face != null) {
            return worldly.canPlaceItemThroughFace(slot, stack, face);
        }
        return true;
    }

    public static ItemStack extract(Container container, int slot, int max, boolean simulate) {
        return extract(container, slot, max, simulate, null);
    }

    public static ItemStack extract(Container container, int slot, int max, boolean simulate, @Nullable Direction face) {
        ItemStack current = container.getItem(slot);
        if (current.isEmpty() || max <= 0) {
            return ItemStack.EMPTY;
        }
        if (container instanceof WorldlyContainer worldly && face != null) {
            if (!worldly.canTakeItemThroughFace(slot, current, face)) {
                return ItemStack.EMPTY;
            }
        }
        int amount = Math.min(max, current.getCount());
        if (simulate) {
            return current.copyWithCount(amount);
        }
        return container.removeItem(slot, amount);
    }

    public static ItemStack insert(Container container, int slot, ItemStack stack, boolean simulate) {
        return insert(container, slot, stack, simulate, null);
    }

    public static ItemStack insert(Container container, int slot, ItemStack stack, boolean simulate, @Nullable Direction face) {
        if (stack.isEmpty()) {
            return ItemStack.EMPTY;
        }
        if (!canInsert(container, slot, stack, face)) {
            return stack;
        }
        ItemStack current = container.getItem(slot);
        int limit = slotLimit(container, slot, stack);
        if (!current.isEmpty() && !ItemStack.isSameItemSameComponents(current, stack)) {
            return stack;
        }
        int space = limit - current.getCount();
        if (space <= 0) {
            return stack;
        }
        int toInsert = Math.min(space, stack.getCount());
        if (!simulate) {
            if (current.isEmpty()) {
                container.setItem(slot, stack.copyWithCount(toInsert));
            } else {
                current.grow(toInsert);
                container.setItem(slot, current);
            }
            container.setChanged();
        }
        int left = stack.getCount() - toInsert;
        return left > 0 ? stack.copyWithCount(left) : ItemStack.EMPTY;
    }
}
