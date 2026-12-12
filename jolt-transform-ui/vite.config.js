import {defineConfig} from 'vite';
import react from '@vitejs/plugin-react';
import {resolve} from 'path';
import {viteStaticCopy} from 'vite-plugin-static-copy';
import tailwindcss from '@tailwindcss/vite';

export default defineConfig({
    test: {
        environment: 'jsdom',
        globals: true,
        setupFiles: './src/test/setup.js',
        css: false,
    },
    plugins: [
        react(),
        tailwindcss(),
        viteStaticCopy({
            targets: [
                {
                    src: 'src/json/**',
                    dest: '',
                    rename: {stripBase: true}
                },
                {
                    src: 'public/images/**',
                    dest: ''
                }
            ]
        })
    ],
    build: {
        outDir: resolve(__dirname, 'target/classes/static'),
        emptyOutDir: true,
    },
    server: {
        port: 3000,
        host: '0.0.0.0',
        proxy: {
            '/api/v1/jolt/transform': {
                target: 'http://localhost:8081',
                changeOrigin: true,
                secure: false
            },
            '/api/v1/ai/generate': {
                target: 'http://localhost:8081',
                changeOrigin: true,
                secure: false
            }
        },
    },
});
