import type { Config } from 'tailwindcss'

export default {
  content: [
    './components/**/*.{js,vue,ts}',
    './layouts/**/*.vue',
    './pages/**/*.vue',
    './plugins/**/*.{js,ts}',
    './app.vue'
  ],
  darkMode: 'class',
  theme: {
    extend: {
      colors: {
        // Venturis custom color palette
        navy: {
          50: '#f0f4f8',
          100: '#d9e5f0',
          200: '#b3cce0',
          300: '#8db3d0',
          400: '#6699c0',
          500: '#4080b0',
          600: '#1a4d7a',
          700: '#143a5c',
          800: '#0f2a42',
          900: '#091a28',
          950: '#050f16'
        },
        petroleum: {
          50: '#f0f8f4',
          100: '#d9f0e5',
          200: '#b3e0cb',
          300: '#8dd1b1',
          400: '#66c297',
          500: '#40b27d',
          600: '#2d8a5f',
          700: '#236b4a',
          800: '#194d35',
          900: '#0f2e20',
          950: '#081710'
        },
        golden: {
          50: '#fef9e7',
          100: '#fdf2c7',
          200: '#fbe48f',
          300: '#f9d757',
          400: '#f7c91f',
          500: '#d4a617',
          600: '#a68312',
          700: '#78600d',
          800: '#4a3d08',
          900: '#1c1a03',
          950: '#0d0b01'
        }
      },
      fontFamily: {
        sans: ['Inter', 'ui-sans-serif', 'system-ui', 'sans-serif'],
        mono: ['JetBrains Mono', 'ui-monospace', 'monospace']
      },
      animation: {
        'pulse-slow': 'pulse 3s cubic-bezier(0.4, 0, 0.6, 1) infinite',
        'fade-in': 'fadeIn 0.3s ease-in-out',
        'slide-in-right': 'slideInRight 0.3s ease-out',
        'slide-in-left': 'slideInLeft 0.3s ease-out'
      },
      keyframes: {
        fadeIn: {
          '0%': { opacity: '0' },
          '100%': { opacity: '1' }
        },
        slideInRight: {
          '0%': { transform: 'translateX(100%)' },
          '100%': { transform: 'translateX(0)' }
        },
        slideInLeft: {
          '0%': { transform: 'translateX(-100%)' },
          '100%': { transform: 'translateX(0)' }
        }
      }
    }
  },
  plugins: []
} satisfies Config
