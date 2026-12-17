# Manual Testing Checklist — SauceDemo E-Commerce

Use this checklist for quick exploratory smoke testing alongside the automated TestNG regression suite.

## 1. Authentication & Session
- [ ] Login page loads cleanly with username, password, and Login button visible.
- [ ] Valid user (`standard_user` / `secret_sauce`) logs in and lands on `/inventory.html`.
- [ ] Invalid password displays clear mismatch error without crashing.
- [ ] Empty username or empty password shows required-field validation message.
- [ ] Locked-out user (`locked_out_user`) displays account locked message.
- [ ] Logging out via the sidebar menu clears session and prevents accessing `/inventory.html` via browser Back button without re-login.

## 2. Products & Sorting
- [ ] Page header displays `Products` and all 6 catalog items load with image, title, description, price, and action button.
- [ ] Sorting `Name (A to Z)` and `Name (Z to A)` reorders items alphabetically.
- [ ] Sorting `Price (low to high)` and `Price (high to low)` reorders items accurately by numeric price.
- [ ] Clicking a product title or image opens its product detail page with working `Back to products` navigation.

## 3. Shopping Cart
- [ ] Clicking `Add to cart` increments the cart badge count and toggles the button to `Remove`.
- [ ] Clicking `Remove` decrements (or hides when zero) the cart badge count and reverts the button to `Add to cart`.
- [ ] Cart icon navigates to `/cart.html` showing correct quantities, names, and unit prices.
- [ ] `Continue Shopping` returns to the Products page while preserving cart contents.

## 4. Checkout Flow
- [ ] Clicking `Checkout` opens `Checkout: Your Information`.
- [ ] Missing First Name, Last Name, or Postal Code triggers the corresponding validation message.
- [ ] Submitting valid details navigates to `Checkout: Overview` with accurate subtotal, tax, and total calculations.
- [ ] Clicking `Finish` displays `Thank you for your order!` and empties the shopping cart.
- [ ] `Back Home` returns the user to the Products catalog.

## 5. UI, Cross-Browser & Responsiveness
- [ ] Verify layout and alignment in Chrome, Edge, and Firefox (no overlapping buttons or clipped text).
- [ ] Verify zero unexpected browser console errors or broken product images.
