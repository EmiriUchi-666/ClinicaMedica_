# Etapa 1: Build de Angular
FROM node:20-alpine AS build
WORKDIR /app

COPY package*.json ./
RUN npm ci

COPY . .
RUN npm run build

# Etapa 2: Servir con Nginx
FROM nginx:1.27-alpine
COPY nginx.conf /etc/nginx/conf.d/default.conf

# Nota: en Angular 17+ el output suele ir a dist/<nombre-proyecto>/browser
# Si tu build genera directamente en dist/<nombre-proyecto>, ajusta la ruta
# Si Angular 19 genera en dist/clinica-web/browser:
COPY --from=build /app/dist/clinica-web/browser/ /usr/share/nginx/html/

EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]