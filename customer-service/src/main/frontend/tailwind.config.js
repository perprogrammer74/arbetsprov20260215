/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{vue,js,ts,jsx,tsx}",
    "./*.vue" // Important: identifies your Customer.vue file
  ],
  theme: {
    extend: {},
  },
  plugins: [],
}