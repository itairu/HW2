package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	// TODO: add the fields:
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored
	private Collectible[] collectibles;
	private int currentCount;

	public NaiveInventory() {
		// TODO: implement
		this.collectibles = new Collectible[INITIAL_CAPACITY];
		this.currentCount = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		// TODO: implement
		if (currentCount >= collectibles.length) {
			resize();
		}
		collectibles[currentCount] = collectible;
		currentCount++;
	}

	private void resize() {
		Collectible[] newCollectibles = new Collectible[collectibles.length * 2];
		for (int i = 0; i < currentCount; i++) {
			newCollectibles[i] = collectibles[i];
		}
		collectibles = newCollectibles;
	}

	@Override
	public float getTotalWeight() {
		// TODO: implement
		float totalWeight = 0.f;
		for (int i = 0; i < currentCount; i++) {
			if (collectibles[i] != null) {
				totalWeight += collectibles[i].getWeight();
			}
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		// TODO: implement
		return currentCount;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		// TODO: implement
		return collectibles;
	}
}
